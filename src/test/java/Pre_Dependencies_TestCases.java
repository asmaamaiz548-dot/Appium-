import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Pre_Dependencies_TestCases extends BaseClass {

HomeActivity MyHomeActivity;
PreReferenceActivity Prereference;
PreRef_Dependencies Dependencies;

@BeforeMethod
    public void PreCondition_BeforeDependencies()
{
    MyHomeActivity=new HomeActivity(driver);
    MyHomeActivity.ClickOnHomePageElement(9);
    Prereference=new PreReferenceActivity(driver);
    Prereference.ClickOnAnyElementInPreReferenceActivity(2);
    Dependencies=new PreRef_Dependencies(driver);
}


@Test
    public void CheckAddingValidWifiName()
{
    Dependencies.ClickOnCheckBox();
    Dependencies.ClickOnWifiSettings();
    Dependencies.Enter_TextInTextField("Vodafone");
    Dependencies.ClickOnOkButton();
}
}
