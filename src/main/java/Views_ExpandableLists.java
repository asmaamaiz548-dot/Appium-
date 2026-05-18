import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class Views_ExpandableLists {

    AndroidDriver driver;
    public final By All_ExpandableList_Elements= AppiumBy.xpath("//android.widget.TextView[@resource-id=\"android:id/text1\"]");
public Views_ExpandableLists(AndroidDriver driver)
{
    this.driver=driver;
}


    public void ClickOnAnyElementOnExpandableListPage(int index)
    {
        List<WebElement> All_ExpandableList = driver.findElements(All_ExpandableList_Elements);

        All_ExpandableList.get(index).click();
    }
}
