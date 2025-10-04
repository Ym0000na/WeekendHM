package tests;

import io.qameta.allure.Description;
import org.openqa.selenium.NoAlertPresentException;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegistrationPage;
import utilities.Driver;

public class US03Test {

    @Test
    @Description("This is a positive test for Names field")
    void US_03_test01(){
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");

        registrationPage.register("John","Doe"); // Perfect Scenario
        String alert = Driver.getDriver().switchTo().alert().getText();
        Assert.assertEquals(alert,"Form submitted!");
        Driver.getDriver().switchTo().alert().accept();

        Driver.closeDriver();
    }

    @Test
    @Description("This is a negative test for first name field using numbers and special characters")
    void US_03_test02(){
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");

//      First Name field accepts only alphabetic characters (A-Z, a-z)
//      Browser shows error message "Only letters allowed" if non-alphabetic
//      characters are entered
        registrationPage.register("John123","Doe");
        Assert.assertEquals(registrationPage.firstName.getAttribute("validationMessage"), "Please match the requested format.");// Numbers


        registrationPage.clear();
        registrationPage.register("John&","Doe"); // Special Character &
        Assert.assertEquals(registrationPage.firstName.getAttribute("validationMessage"), "Please match the requested format.");// Numbers

        registrationPage.clear();
        registrationPage.register("John#","Doe"); // Special Character #
        Assert.assertEquals(registrationPage.firstName.getAttribute("validationMessage"), "Please match the requested format.");// Numbers

        registrationPage.clear();
        registrationPage.register("John@","Doe"); // Special Character @
        Assert.assertEquals(registrationPage.firstName.getAttribute("validationMessage"), "Please match the requested format.");// Numbers

        registrationPage.clear();
        registrationPage.register("John$","Doe"); // Special Character $
        Assert.assertEquals(registrationPage.firstName.getAttribute("validationMessage"), "Please match the requested format.");// Numbers

        Driver.closeDriver();
    }



    @Test
    @Description("This is a negative test for last name field using numbers and special characters")
    void US_03_test03(){
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");

//       Last Name field accepts only alphabetic characters (A-Z, a-z)
//      Browser shows error message "Only letters allowed" if non-alphabetic
//      characters are entered
        registrationPage.register("John","Doe123"); // Numbers
        Assert.assertEquals(registrationPage.lastName.getAttribute("validationMessage"), "Please match the requested format.");// Numbers

        registrationPage.clear();
        registrationPage.register("John","Doe&"); // Special Character &
        Assert.assertEquals(registrationPage.lastName.getAttribute("validationMessage"), "Please match the requested format.");// Numbers

        registrationPage.clear();
        registrationPage.register("John","Doe#"); // Special Character #
        Assert.assertEquals(registrationPage.lastName.getAttribute("validationMessage"), "Please match the requested format.");// Numbers

        registrationPage.clear();
        registrationPage.register("John","Doe@"); // Special Character @
        Assert.assertEquals(registrationPage.lastName.getAttribute("validationMessage"), "Please match the requested format.");// Numbers

        registrationPage.clear();
        registrationPage.register("John","Doe&"); // Special Character $
        Assert.assertEquals(registrationPage.lastName.getAttribute("validationMessage"), "Please match the requested format.");// Numbers

        Driver.closeDriver();
    }

    @Test
    @Description("This is a negative test for names fields trying to submit empty form")
    void US_03_test04(){
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");

//      Both fields are required
        registrationPage.register("","Doe"); // Empty First Name
        Assert.assertFalse(isAlertPresent());

        registrationPage.clear();
        registrationPage.register("John",""); // Empty Last Name
        Assert.assertFalse(isAlertPresent());

        registrationPage.clear();
        registrationPage.register("",""); // Empty Both
        Assert.assertFalse(isAlertPresent());

        Driver.closeDriver();
    }

    @Test
    @Description("This test checks the placeholder text for names fields")
    void US_03_test05() {
        RegistrationPage registrationPage = new RegistrationPage();
        Driver.getDriver().get("https://claruswaysda.github.io/Registration.html");

//      Placeholder text guides users: "Enter your first name" and "Enter your last
        Assert.assertTrue(registrationPage.isFirstNamePlaceholderDisplayed());
        Assert.assertTrue(registrationPage.isLastNamePlaceholderDisplayed());

        Driver.closeDriver();
    }


    boolean isAlertPresent() {
        try {
            Driver.getDriver().switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }
}
