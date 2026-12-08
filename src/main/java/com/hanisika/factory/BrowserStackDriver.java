
package com.hanisika.factory;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class BrowserStackDriver {

    public static WebDriver createDriver() {

        try {
            String username = System.getenv("BROWSERSTACK_USERNAME");
            String accessKey = System.getenv("BROWSERSTACK_ACCESS_KEY");

            if (username == null || accessKey == null) {
                throw new RuntimeException(
                    "BrowserStack credentials are missing!"
                );
            }

            ChromeOptions options = new ChromeOptions();

            options.setBrowserVersion("latest");
            options.setPlatformName("Windows 11");

            Map<String, Object> browserStackOptions = new HashMap<>();

            browserStackOptions.put("userName", username);
            browserStackOptions.put("accessKey", accessKey);
            browserStackOptions.put("buildName", "SauceDemo Automation");
            browserStackOptions.put("sessionName", "Login Test");

            options.setCapability(
                "bstack:options", browserStackOptions
            );

            URL browserStackUrl = new URL(
                "https://hub-cloud.browserstack.com/wd/hub"
            );

            return new RemoteWebDriver(browserStackUrl, options);

        } catch (Exception e) {
            throw new RuntimeException(
                "Could not start BrowserStack session", e
            );
        }
    }
}
