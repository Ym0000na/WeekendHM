package pages;

import com.github.javafaker.Faker;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import utilities.Driver;

public class RegistrationPage {


    public RegistrationPage() {
        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(id = "ssn")
    public WebElement ssn;

    @FindBy (xpath = "//input[@placeholder='123-45-6789']")
    public WebElement ssnPlaceholder;

    @FindBy(id = "firstName")
    public WebElement firstName;

    @FindBy (xpath = "//input[@placeholder='Enter your first name']")
    public WebElement firstNamePlaceholder;

    @FindBy (xpath = "//input[@placeholder='Enter your last name']")
    public WebElement lastNamePlaceholder;

    @FindBy(id = "lastName")
    public WebElement lastName;

    @FindBy(xpath = "//label[@for='female']")
    public WebElement gender;

    @FindBy (id = "job")
    public WebElement jobTitle;

    @FindBy (id = "cv")
    public WebElement cv;

    @FindBy (id = "username")
    public WebElement username;

    @FindBy (id = "email")
    public WebElement email;

    @FindBy (id = "password")
    public WebElement password;

    @FindBy (xpath = "//button[@type='submit']")
    public WebElement registerButton;



    public void register(String firstName, String lastName){
        Faker faker = new Faker();
        ssn.sendKeys(faker.idNumber().ssnValid());
        this.firstName.sendKeys(firstName);
        this.lastName.sendKeys(lastName);
        gender.click();
        new Select(jobTitle).selectByValue("developer");
        cv.sendKeys("C:/Users/Youmna Sh/Downloads/User Stories and Acceptance Criteria - User Registration.pdf");
        username.sendKeys(faker.name().username());
        email.sendKeys(faker.internet().emailAddress());
        password.sendKeys(faker.internet().password(8,16,true,true,true));
        registerButton.click();

    }

    public void register2(String ssn){
        Faker faker = new Faker();
        this.ssn.sendKeys(ssn);
        firstName.sendKeys(faker.name().firstName());
        lastName.sendKeys(faker.name().lastName());
        gender.click();
        new Select(jobTitle).selectByValue("developer");
        cv.sendKeys("C:/Users/Youmna Sh/Downloads/User Stories and Acceptance Criteria - User Registration.pdf");
        username.sendKeys(faker.name().username());
        email.sendKeys(faker.internet().emailAddress());
        password.sendKeys(faker.internet().password(8,16,true,true,true));
        registerButton.click();

    }

    public void clear(){
        ssn.clear();
        firstName.clear();
        lastName.clear();
        cv.clear();
        username.clear();
        email.clear();
        password.clear();
    }

    public boolean isFirstNamePlaceholderDisplayed(){
        return firstNamePlaceholder.isDisplayed();
    }

    public boolean isLastNamePlaceholderDisplayed(){
        return lastNamePlaceholder.isDisplayed();
    }

    public boolean isSsnPlaceholderDisplayed(){
        return ssnPlaceholder.isDisplayed();
    }
}
