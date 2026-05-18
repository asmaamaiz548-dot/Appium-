import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebElement;

public class Views_DragAndDrop {
    AndroidDriver driver;

    public final By FirstCircle= AppiumBy.id("io.appium.android.apis:id/drag_dot_1");
    public final By SecondCircle=AppiumBy.id("io.appium.android.apis:id/drag_dot_2");

    public Views_DragAndDrop(AndroidDriver driver)
    {
        this.driver=driver;
    }

    public void DragandDrop()
    {
        // Java
        ((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) driver.findElement(FirstCircle)).getId(),
                "endX", 632,
                "endY", 553,
                "speed",500
        ));
    }
}

