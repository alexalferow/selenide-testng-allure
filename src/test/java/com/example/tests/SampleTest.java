package com.example.tests;

import com.codeborne.selenide.Configuration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static com.codeborne.selenide.Selenide.*;
import org.testng.Assert;

public class SampleTest {

    @BeforeClass
    public void setup() {
        Configuration.headless = true;
        Configuration.browser = "chrome";
        Configuration.timeout = 5000;
    }

    @Test(description = "Open Google and check title")
    public void googleTitleShouldContainGoogle() {
        open("https://www.google.com");
        String pageTitle = title();
        Assert.assertTrue(pageTitle.contains("Google"), "Page title should contain 'Google'");
    }
}
