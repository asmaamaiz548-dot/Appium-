import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ViewsActivity {
    AndroidDriver driver;
    public final By All_Views_Element = AppiumBy.xpath("//android.widget.TextView[@resource-id=\"android:id/text1\"]");

    public ViewsActivity(AndroidDriver driver)
    {
        this.driver=driver;
    }

    public void ClickOnAnyElementOnViewsPage(int index)
    {
        List<WebElement> All_Views = driver.findElements(All_Views_Element);

        All_Views.get(index).click();
    }
}
