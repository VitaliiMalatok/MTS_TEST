import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;

@Epic("A1 Website")
@Feature("Website availability")
public class Test extends BaseTest {
    @org.testng.annotations.Test
    @Story("Open A1 website")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that the A1 website opens successfully")
    public void checkA1PageIsLoaded() {
        String currentUrl = driver.getCurrentUrl();
        String title = driver.getTitle();

        Assert.assertTrue(currentUrl.toLowerCase().contains("a1.by"),
                "A1 website was not opened. Current URL: " + currentUrl);
        Assert.assertFalse(title == null || title.trim().isEmpty(),
                "A1 page title is empty");
    }
}
