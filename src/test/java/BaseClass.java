import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.MalformedURLException;
import java.net.URL;

public class BaseClass {
    AndroidDriver driver;

    @BeforeMethod
    public void SetUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setAutomationName("UiAutomator2");
        options.setPlatformName("Android");
        options.setPlatformVersion("16");
        options.setDeviceName("emulator-5554");
        options.setApp("Downloads\\ApiDemos-release.apk");

        //Code --> Appium Server--> UiAutomator2 --> Emulator

         driver = new AndroidDriver(new URL("http://127.0.0.1:4723/") , options);
    }

    @AfterMethod
    public void Quit()
    {
        driver.quit();
    }
}
