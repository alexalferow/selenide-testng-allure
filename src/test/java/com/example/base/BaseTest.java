package com.example.base;

import com.codeborne.selenide.Configuration;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseTest {

    @BeforeClass
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.headless = true; // set to false to see browser
        Configuration.timeout = 15000;
        Configuration.browserSize = "1920x1080";
        Configuration.pageLoadStrategy = "normal";

        // Chrome options for headless mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments(
                "--window-size=1920,1080",
                "--disable-gpu",
                "--disable-extensions",
                "--disable-infobars",
                "--no-sandbox",
                "--disable-dev-shm-usage");

        Configuration.browserCapabilities = options;
    }

}
