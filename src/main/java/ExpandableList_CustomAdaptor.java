import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebElement;

public class ExpandableList_CustomAdaptor {
    AndroidDriver driver;
    public final By People_Names = AppiumBy.androidUIAutomator("new UiSelector().text(\"People Names\")");
public ExpandableList_CustomAdaptor(AndroidDriver driver)
{
    this.driver=driver;
}


public void LongPress()
{
    // Java
    ((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
            "elementId", ((RemoteWebElement) driver.findElement(People_Names)).getId()
    ));
}
}
