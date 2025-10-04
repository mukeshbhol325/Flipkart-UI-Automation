package com.BaseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Library {

    public static WebDriver driver;
    public static Properties prop;
    public static Logger logger = LogManager.getLogger(Library.class);

    public void launchApplication() throws IOException {

        FileInputStream input = new FileInputStream("src/test/resources/Properties/Config.Property");
        prop = new Properties();
        prop.load(input);

        try {
            if (prop.getProperty("browser").equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
                logger.info("******************************************Launched Chrome browser");
            } else if (prop.getProperty("browser").equalsIgnoreCase("firefox")) {
                driver = new FirefoxDriver();
                logger.info("***************************************Launched Firefox browser");
            }

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get(prop.getProperty("url"));
            logger.info("Navigated to URL: " + prop.getProperty("url"));
        } catch (Exception e) {
            logger.error("******************************************Browser did not launch", e);
        }
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
            logger.info("Driver closed successfully");
            
        }
    }
}
