package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byCssSelector;
import static com.codeborne.selenide.Selenide.$;

public class SearchPage {

    private final SelenideElement searchInput = $("#search_text_input");
    private final SelenideElement searchButton = $(".button_holder img");


    private final SelenideElement resultsContainer = $("#main_column");


    private final SelenideElement firstResult = $("#main_column .search_result a[href]");

    public void searchUser(String name) {
        searchInput.shouldBe(visible).setValue(name);
        searchButton.shouldBe(visible).click();
    }

    public void openFirstResult() {
        firstResult.shouldBe(visible).click();
    }

    public boolean isResultsPageDisplayed() {
        return resultsContainer.shouldBe(visible).isDisplayed();
    }
}