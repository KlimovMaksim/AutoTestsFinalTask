package ru.klimov.utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;


public class AppiumDriverManager {
    private static AppiumDriver driver;

    public static AppiumDriver getDriver() {
        if (driver == null) {
            driver = createDriver();
        }
        return driver;
    }

    private static AppiumDriver createDriver() {
        try {
            UiAutomator2Options options = new UiAutomator2Options();
            options.setPlatformName(Config.APPIUM_PLATFORM_NAME);
            options.setPlatformVersion(Config.APPIUM_PLATFORM_VERSION);
            options.setDeviceName(Config.APPIUM_DEVICE_NAME);
            options.setAppPackage(Config.APPIUM_APP_PACKAGE);
            options.setAppActivity(Config.APPIUM_APP_ACTIVITY);
            options.setAutomationName(Config.APPIUM_AUTOMATION_NAME);
            options.setNoReset(true);
            options.setFullReset(false);

            URL serverUrl = new URL(Config.APPIUM_SERVER_URL);
            AndroidDriver androidDriver = new AndroidDriver(serverUrl, options);
            androidDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Config.APPIUM_TIMEOUT));

            return androidDriver;
        } catch (MalformedURLException e) {
            throw new RuntimeException("Неверный URL сервера Appium: " + Config.APPIUM_SERVER_URL, e);
        }
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
