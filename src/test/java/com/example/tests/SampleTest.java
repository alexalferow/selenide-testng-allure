package com.example.tests;

import com.example.base.BaseTest;
import com.codeborne.selenide.*;
import org.testng.Assert;
import io.qameta.allure.Step;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.ScrollIntoViewOptions.*;
import static com.codeborne.selenide.ScrollIntoViewOptions.Block.*;

public class SampleTest extends BaseTest {
    @Test(description = "Search for QA on IMDb and verify title and cast details")
    @Step("IMDb search and verify second result")
    public void imdbSearchAndVerifySecondResult() {

        open("https://www.imdb.com/");

        // Search for "QA"
        SelenideElement searchInput = $("input[placeholder='Search IMDb']");
        searchInput.shouldBe(visible).shouldBe(enabled);
        searchInput.setValue("QA");

        // Wait for dropdown and ensure at least 2 results
        ElementsCollection results = $$("ul[role='listbox'] li a");
        results.shouldBe(CollectionCondition.sizeGreaterThan(1));

        // Capture the second result title
        String secondTitle = results.get(1).getText().trim();
        System.out.println("Second search result title: " + secondTitle);

        // Click on the second title
        results.get(1).click();

        // Wait for title to fully load
        SelenideElement movieTitleElement = $("h1[data-testid='hero__pageTitle']");
        movieTitleElement.shouldBe(visible);
        movieTitleElement.shouldNotHave(text("Loading"));

        String openedTitle = movieTitleElement.getText().trim();
        for (int i = 0; i < 5; i++) {
            if (openedTitle.contains(secondTitle))
                break;
            sleep(1000);
            openedTitle = movieTitleElement.getText().trim();
        }

        System.out.println("Opened page title: " + openedTitle);
        Assert.assertTrue(
                openedTitle.contains(secondTitle) || secondTitle.contains(openedTitle),
                "Page title should contain the second title from dropdown. Expected: " + secondTitle + " but got: "
                        + openedTitle);

        // Scroll down to "Top cast" section
        SelenideElement topCastSection = $("section[data-testid='title-cast']");
        topCastSection.scrollIntoView(instant().block(start));

        // Wait until cast items are visible (IMDb lazy-loads)
        ElementsCollection topCast = $$("section[data-testid='title-cast'] [data-testid='title-cast-item']");
        topCast.shouldBe(CollectionCondition.sizeGreaterThan(0)); // wait for at least 1

        System.out.println("Found " + topCast.size() + " cast items.");

        // Select 3rd actor
        SelenideElement thirdActor = topCast.get(2).$("a[data-testid='title-cast-item__actor']");
        thirdActor.scrollIntoView(instant().block(start)).shouldBe(visible);
        String thirdActorName = thirdActor.getText().trim();
        System.out.println("Third actor name: " + thirdActorName);

        // Click on actor profile
        thirdActor.click();

        // Verify correct profile opened
        SelenideElement profileNameElement = $("h1[data-testid='hero__pageTitle']");
        profileNameElement.shouldBe(visible);
        String profileName = profileNameElement.getText().trim();
        System.out.println("Opened profile name: " + profileName);

        Assert.assertTrue(
                profileName.contains(thirdActorName) || thirdActorName.contains(profileName),
                "Opened profile name should match actor's name. Expected: " + thirdActorName + ", got: " + profileName);

    }
}
