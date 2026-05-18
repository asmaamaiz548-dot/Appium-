import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ExpandableList_CustomAdaptorTC extends BaseClass{

    HomeActivity MyhomeActivity;
    ViewsActivity MyViews;
    Views_ExpandableLists expandableLists;
    ExpandableList_CustomAdaptor customAdaptor;

    @BeforeMethod
    public void PreCondition_BeforeCustomAdaptorTC()
    {
        MyhomeActivity=new HomeActivity(driver);
        MyhomeActivity.ClickOnHomePageElement(11);
        MyViews=new ViewsActivity(driver);
        MyViews.ClickOnAnyElementOnViewsPage(8);
        expandableLists=new Views_ExpandableLists(driver);
        expandableLists.ClickOnAnyElementOnExpandableListPage(0);

        customAdaptor=new ExpandableList_CustomAdaptor(driver);
    }


    @Test
    public void CheckAppearanceOfSampleMenu()
    {
        customAdaptor.LongPress();
    }
}
