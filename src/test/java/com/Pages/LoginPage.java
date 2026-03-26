package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage {
    WebDriver driver;
    By userName = By.name("username");
    By password = By.name("password");
    By titleText = By.xpath("//h5[normalize-space()='Login']");
    By login = By.xpath("//button[normalize-space()='Login']");
    By errorMessage = By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']");
    
    By dashboard = By.xpath("//h6[text()='Dashboard']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    
    public void setUserName(String strUserName) {
        driver.findElement(userName).sendKeys(strUserName);
    }

    
    public void setPassword(String strPassword) {
        driver.findElement(password).sendKeys(strPassword);
    }
 
    public void clickLogin() {
        driver.findElement(login).click();
    }

   
    public void verifyPageTitle() {
        String loginPageTitle = driver.findElement(titleText).getText();
        Assert.assertTrue(loginPageTitle.contains("Login"));
    }

   
    public void verifyErrorMessage() {
        String invalidCredentialErrorMessage = 
        driver.findElement(errorMessage).getText();
        Assert.assertTrue(invalidCredentialErrorMessage.contains("Invalid credentials"));
    }

    
    public void verifyDashboard() {
        String dashboardText = driver.findElement(dashboard).getText();
        Assert.assertTrue(dashboardText.contains("Dashboard"));
    }

public void login(String strUserName, String strPassword) {
	this.setUserName(strUserName);
	this.setUserName(strPassword);
	this.clickLogin();
}
	
}