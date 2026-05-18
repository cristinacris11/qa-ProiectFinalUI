package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class ProfilePage {

    private final SelenideElement profileName = $("body");

    public void verifyProfileName(String name) {
        profileName.shouldBe(visible)
                .shouldHave(text(name));
    }
}