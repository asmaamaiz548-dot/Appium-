import io.appium.java_client.AppiumBy;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Arrays;

public class HomeActivityTestCases extends BaseClass  {

    HomeActivity MyhomeActivity;

    @Test
    public void ClickOnAnimation()
    {
        MyhomeActivity=new HomeActivity(driver);
        MyhomeActivity.ClickOnHomePageElement(3);
        driver.navigate().back();
        MyhomeActivity.ClickOnHomePageElement(0);
    }



}
