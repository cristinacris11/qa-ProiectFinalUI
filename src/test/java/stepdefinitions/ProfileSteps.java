package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SearchPage;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class ProfileSteps {

    SearchPage searchPage = new SearchPage();

    @When("Caută utilizatorul după numele {string} în bara de căutare")
    public void searchUser(String name) {
        searchPage.searchUser(name);
    }

    @When("Selectează utilizatorul din lista de rezultate")
    public void selectUser() {
        searchPage.openFirstResult();
    }

    @Then("Profilul lui {string} este afișat cu succes")
    public void verifyProfile(String name) {
        webdriver().shouldHave(urlContaining(name.replace(" ", "_").toLowerCase()));
    }
}