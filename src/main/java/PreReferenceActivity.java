import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class PreReferenceActivity {

    AndroidDriver driver;
    public final By All_PreRefrenceElements = AppiumBy.xpath("//android.widget.TextView[@resource-id=\"android:id/text1\"]");

    public PreReferenceActivity(AndroidDriver driver)
    {
        this.driver=driver;
    }

    public void ClickOnAnyElementInPreReferenceActivity(int index)
    {
        List<WebElement> All_Elements = driver.findElements(All_PreRefrenceElements);

        All_Elements.get(index).click();
    }
}
