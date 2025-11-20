package testcases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import pages.RegisterationPage;

public class RegisterationTest extends BaseTest{
    @Test
    public void completeRegistrationForm() {
        RegisterationPage registerPage;
        registerPage = new RegisterationPage(driver);
        registerPage.FillName(fake.name().firstName());
        registerPage.FillEmail(fake.internet().safeEmailAddress());
        registerPage.SubmitSignUpForm();
        registerPage.FillPassword(fake.internet().password());
        registerPage.FillFirstName(fake.name().firstName());
        registerPage.FillLastName(fake.name().lastName());
        registerPage.FillAddress(fake.address().streetAddress());
        registerPage.FillState(fake.address().state());
        registerPage.FillCity(fake.address().city());
        registerPage.FillZipCode(fake.address().zipCode());
        registerPage.FillMobile(fake.phoneNumber().cellPhone());
        registerPage.CreateAccForm();


    }
}
