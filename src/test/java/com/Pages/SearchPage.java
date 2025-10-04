package com.Pages;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.BaseClass.Library;
import com.ReusableFunctions.SeleniumReusable;
import com.Utilities.ExcelUtility;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class SearchPage extends Library {

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    SeleniumReusable se;

    // Flipkart Search box
    @FindBy(xpath = "//input[@name='q']")
    WebElement Searchtext;

    // Flipkart logo (reliable locator for Home screen check)
    @FindBy(xpath = "//img[@title='Flipkart']")
    WebElement Homepage;

    // First search result title or container
    @FindBy(xpath = "//div[contains(@class,'KzDlHZ')]")
    WebElement Searchresult;

    // Login popup close button
    @FindBy(xpath = "//button[contains(text(),'✕')]")
    WebElement ClosePopup;
    
 // Collect all mobile titles (entire results)
    @FindBy(xpath="//div[@class='col col-7-12']")
    List<WebElement> Entireresult;

    // First mobile title only
    @FindBy(xpath="(//div[@class='col col-7-12'])[1]")
    WebElement firstProduct;
    
    
    


    public void Search(String Text) {
        se = new SeleniumReusable(driver);
        se.EnterValue(Searchtext, Text);
    }

    public void Clicksearch() {
        Searchtext.sendKeys(Keys.ENTER);
    }

    public void homescreen() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Close popup if it appears
        try {
            wait.until(ExpectedConditions.visibilityOf(ClosePopup)).click();
            System.out.println("Popup closed successfully.");
        } catch (Exception e) {
            System.out.println("Popup not displayed.");
        }

        // Verify home page by checking Flipkart logo
        WebElement home = wait.until(ExpectedConditions.visibilityOf(Homepage));
        System.out.println("Home page displayed: " + home.isDisplayed());
    }

    public void result() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement resultElement = wait.until(ExpectedConditions.visibilityOf(Searchresult));
        System.out.println("Search result displayed: " + resultElement.isDisplayed());
        System.out.println("Page Title: " + driver.getTitle());
    }
    
    public void printentireresult() {
    	se.MultipleGettext(Entireresult);
    }
    
    public void Print1stresult() {
    	se.getValue(firstProduct);
    }
    
    public void Searchwithexcel() throws EncryptedDocumentException, IOException, InterruptedException {
    	se=new SeleniumReusable(driver);
    	ExcelUtility excel=new ExcelUtility("src/test/resources/TestData/Flipkart_TestData.xlsx");
    	excel.setCellData("Sheet1", 0, 1, "Test Results");
    	for(int i=1;i<=6;i++) {
    		String Expected=excel.getCellData("Sheet1", i, 0);
    		se.EnterValue(Searchtext, Expected);
    		Searchtext.sendKeys(Keys.ENTER);
    		se.waits();
    		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    		String dynamicXpath = "//span[normalize-space()='" + Expected + "']";
		    WebElement Actual = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(By.xpath(dynamicXpath))
		    );
		    if(Expected.equalsIgnoreCase(Actual.getText())) {
		    	excel.setCellData("Sheet1", i, 1, "Passed");
		    }
		    else {
		    	excel.setCellData("Sheet1", i, 1, "Fail");
		    }
    		se.navigateback();
    		}
    }
}
