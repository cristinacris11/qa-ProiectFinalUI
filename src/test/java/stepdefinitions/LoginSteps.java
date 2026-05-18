package stepdefinitions;

import io.cucumber.java.en.*;
import pages.FeedPage;
import pages.LoginPage;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();
    FeedPage feedPage = new FeedPage();

    @Given("Utilizatorul se află pe pagina de login hapifyMe")
    public void openLogin() {
        loginPage.openLoginPage();
    }

    @When("Introduce email-ul {string} și parola {string}")
    public void enterCreds(String email, String password) {
        loginPage.enterCredentials(email, password);
    }

    @And("Apasă pe butonul de login")
    public void clickLogin() {
        loginPage.clickLogin();
    }

    @Then("Este redirecționat către pagina principală (Feed)")
    public void checkFeed() {
        feedPage.verifyOnFeed();
    }

    @Then("Un mesaj de eroare corespunzător este afișat")
    public void error() {
        loginPage.verifyErrorMessage();
    }
}