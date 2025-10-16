package com.example.base;

import com.codeborne.selenide.Configuration;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    @BeforeClass
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.headless = false;
        Configuration.timeout = 12000;
        Configuration.browserSize = "1920x1080";
        Configuration.pageLoadStrategy = "normal";
    }
}
