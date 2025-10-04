package com.Hooks;

import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import com.BaseClass.Library;
import com.ReusableFunctions.SeleniumReusable;

public class hooks extends Library {

    public static Scenario scenario;
    SeleniumReusable se;

    @Before
    public void test(Scenario cucumberScenario) throws IOException {
        scenario = cucumberScenario;
        launchApplication();
    }

    @After
    public void cleanup(Scenario cucumberScenario) throws InterruptedException {
    	Thread.sleep(4000);
    	attachScreenshotWithText(scenario,"FlipkartScreenshot");
    	se=new SeleniumReusable(driver);
    	se.closeup();
    }
    
    public void attachScreenshotWithText(Scenario scenario, String message) {
        try {
            // Take screenshot as bytes
            final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            // Generate unique name using timestamp
            String timestamp = String.valueOf(System.currentTimeMillis());
            String attachmentName = message + "_" + timestamp;

            // Attach screenshot with unique name
            scenario.attach(screenshot, "image/png", attachmentName);

            // Attach text separately as plain text
            scenario.log("INFO: " + message);

        } catch (Exception e) {
            System.out.println("Failed to attach screenshot with text: " + e.getMessage());
        }
    }

}
