package stepdefinitions;

import io.cucumber.java.en.*;
import pages.FeedPage;
import pages.LoginPage;

public class PostSteps {

    FeedPage feedPage = new FeedPage();
    LoginPage loginPage = new LoginPage();

    @Given("Utilizatorul este autentificat în aplicație cu contul de test")
    public void login() {
        loginPage.openLoginPage();
        loginPage.enterCredentials("dad@yahoo.com", "Test123!");
        loginPage.clickLogin();
    }

    @Given("Utilizatorul se află pe pagina principală a feed-ului")
    public void openFeed() {
        feedPage.verifyOnFeed();
    }

    @When("Introduce textul {string} în zona de postare")
    public void writePost(String text) {
        feedPage.writePost(text);
    }

    @And("Apasă pe butonul {string}")
    public void clickPostButton(String button) {
        feedPage.clickPost();
    }

    @Then("Noua postare ar trebui să fie vizibilă în vârful feed-ului")
    public void verifyPost() {
        feedPage.verifyPost("Salutare! Acesta este un test automatizat cu Selenide.");
    }
}