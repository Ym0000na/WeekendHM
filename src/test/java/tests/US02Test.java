package tests;

import com.aventstack.extentreports.Status;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegistrationPage;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ExtentReportManager;
import com.aventstack.extentreports.Status;

public class US02Test {

    @Test
    void US_02_test01() {
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");
        ExtentReportManager.log(Status.INFO, "Navigated to: "+ Driver.getDriver().getCurrentUrl());

        registrationPage.register2("123-45-6789"); // Perfect Scenario
        String alert = Driver.getDriver().switchTo().alert().getText();
        Assert.assertEquals(alert, "Form submitted!");
        Driver.getDriver().switchTo().alert().accept();

        Driver.closeDriver();
    }

    @Test
    void US_02_test02() {
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");
        ExtentReportManager.log(Status.INFO, "Navigated to: "+ Driver.getDriver().getCurrentUrl());

//      SSN field accepts only the format: XXX-XX-XXXX
//      Only numeric digits and hyphens are accepted in the specified pattern
        registrationPage.register2("123456789"); // Missing dashes
        Assert.assertEquals(registrationPage.ssn.getAttribute("validationMessage"), "Please match the requested format.");

        registrationPage.clear();
        registrationPage.register2("123-45-678"); // Missing number
        Assert.assertEquals(registrationPage.ssn.getAttribute("validationMessage"), "Please match the requested format.");

        registrationPage.clear();
        registrationPage.register2("123-45-678s"); // Using a letter
        Assert.assertEquals(registrationPage.ssn.getAttribute("validationMessage"), "Please match the requested format.");

        registrationPage.clear();
        registrationPage.register2("123-45-678$"); // Using a special character
        Assert.assertEquals(registrationPage.ssn.getAttribute("validationMessage"), "Please match the requested format.");


        Driver.closeDriver();
    }

    @Test
    void US_02_test03() {
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");
        ExtentReportManager.log(Status.INFO, "Navigated to: "+ Driver.getDriver().getCurrentUrl());

//        SSN field shows placeholder text "123-45-6789" as an example
        Assert.assertTrue(registrationPage.isSsnPlaceholderDisplayed());
        Driver.closeDriver();
    }
}