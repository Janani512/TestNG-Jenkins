package com.Tests;

import org.testng.annotations.Test;
import com.Pages.DashboardPage;
import com.Pages.LoginPage;
import com.Utilities.DPExcel;

public class DashboardTests extends BaseTest {

    @Test(dataProvider = "excelData", dataProviderClass = DPExcel.class, description 
    = "Verify Dashboard Page using Data Driven approach" )
    public void dashboardTest(String username, String password) {

        // Use ThreadLocal driver
        LoginPage objLogin = new LoginPage(getDriver());

        // Login using Excel data
        objLogin.login(username, password);

        // Validate only for valid credentials
        if (username.equalsIgnoreCase("Admin")) {
            DashboardPage objDashboardPage = new DashboardPage(getDriver());

            // Verify dashboard elements
            objDashboardPage.verifyDashboardPageTitle();
            objDashboardPage.verifyQuickLaunchOptions();
        } 
        else {
            // Optional: skip invalid users for dashboard test
            System.out.println("Skipping dashboard validation for invalid user: " 
                                + username);
        }
    }
}