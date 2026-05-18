package hooks;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import static com.codeborne.selenide.Selenide.open;

public class Hooks {

    @Before
    public void setUp() {
        Configuration.baseUrl = "https://apps.qualiadept.eu/hapifyme";
        Configuration.browser = "chrome";
        Configuration.timeout = 10000;

        open("/login_register.php");
    }

    @After
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}
