package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    private final SelenideElement emailInput = $("#emailId");
    private final SelenideElement passwordInput = $("#passwordId");
    private final SelenideElement loginButton = $("input[name='login_button']");
    private final SelenideElement errorMessage = $("#log_inv");

    public void openLoginPage() {
        open("/login_register.php");
    }

    public void enterCredentials(String email, String password) {
        emailInput.setValue(email);
        passwordInput.setValue(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public void verifyErrorMessage() {
        errorMessage.shouldBe(visible);
        errorMessage.shouldHave(text("Email or password was incorrect"));
    }
}