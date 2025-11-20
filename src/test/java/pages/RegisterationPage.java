package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegisterationPage extends BasePage{

    public RegisterationPage(WebDriver driver){
        super(driver);
    }

    // Locators

    private final By signupNameLocator = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmailLocator = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButtonLocator = By.cssSelector("button[data-qa='signup-button']");
    private final By genderRadiosLocator = By.name("title");
    private final By passwordFieldLocator = By.id("password");
    private final By daysDropdownLocator = By.id("days");
    private final By monthsDropdownLocator = By.id("months");
    private final By yearsDropdownLocator = By.id("years");
    private final By firstNameLocator = By.id("first_name");
    private final By lastNameLocator = By.id("last_name");
    private final By addressLocator = By.id("address1");
    private final By countryDropdownLocator = By.id("country");
    private final By stateLocator = By.id("state");
    private final By cityLocator = By.id("city");
    private final By zipcodeLocator = By.id("zipcode");
    private final By mobileLocator = By.id("mobile_number");
    private final By createAccountButtonLocator = By.cssSelector("button[data-qa='create-account']");

    //Actions

    public void FillName(String name) {
      WebElement nameInput =  driver.findElement(signupNameLocator);
      nameInput.sendKeys(name);
    }
    public void FillEmail(String email) {
        WebElement emailInput =  driver.findElement(signupEmailLocator);
        emailInput.sendKeys(email);
    }
    public void SubmitSignUpForm() {
        WebElement SignUpBtn =  driver.findElement(signupButtonLocator);
        SignUpBtn.click();
    }
    public void FillPassword(String password) {
        WebElement passwordInput = driver.findElement(passwordFieldLocator);
        passwordInput.sendKeys(password);
    }
    public void FillFirstName(String firstname) {
        WebElement firstnameInput = driver.findElement(firstNameLocator);
        firstnameInput.sendKeys(firstname);
    }
    public void FillLastName(String lastname) {
        WebElement lastnameInput = driver.findElement(lastNameLocator);
        lastnameInput.sendKeys(lastname);
    }
    public void FillAddress(String address) {
        WebElement addressInput = driver.findElement(addressLocator);
        addressInput.sendKeys(address);
    }
    public void FillState(String state) {
        WebElement StateInput = driver.findElement(stateLocator);
        StateInput.sendKeys(state);
    }
    public void FillCity(String city) {
        WebElement CityInput = driver.findElement(cityLocator);
        CityInput.sendKeys(city);
    }
    public void FillZipCode(String zipcode) {
        WebElement ZipCodeInput = driver.findElement(zipcodeLocator);
        ZipCodeInput.sendKeys(zipcode);
    }
    public void FillMobile(String mobile) {
        WebElement MobileInput = driver.findElement(mobileLocator);
        MobileInput.sendKeys(mobile);
    }
    public void CreateAccForm() {
        WebElement CreateAccBtn =  driver.findElement(createAccountButtonLocator);
        CreateAccBtn.click();






}
