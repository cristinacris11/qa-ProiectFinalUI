package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class FeedPage {

    // ===================== POST =====================
    private final SelenideElement postTextArea = $("textarea[name='post_text']");
    private final SelenideElement postButton = $("#post_button");
    private final SelenideElement firstPost = $("#post_body .post_body_content");

    // ===================== SEARCH =====================
    private final SelenideElement searchInput = $("#search_text_input");
    private final SelenideElement firstSearchResult = $(".search_result a");

    // ===================== POST METHODS =====================
    public void verifyOnFeed() {
        postTextArea.shouldBe(visible);
    }

    public void writePost(String text) {
        postTextArea.setValue(text);
    }

    public void clickPost() {
        postButton.shouldBe(visible).click();
    }

    public void verifyPost(String expectedText) {
        firstPost.shouldBe(visible)
                .shouldHave(text(expectedText));
    }


    public void searchUser(String name) {
        searchInput.setValue(name);
        searchInput.pressEnter();

        $(".search_result").shouldBe(visible);
    }

    public void selectFirstUser() {
        firstSearchResult.shouldBe(visible).click();
    }
}