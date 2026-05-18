import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Views_DragAndDropTC extends BaseClass {
    HomeActivity MyhomeActivity;
    ViewsActivity MyViews;
    Views_DragAndDrop dragAndDrop;

    @BeforeMethod
    public void PreCondition_BeforeCustomAdaptorTC()
    {
        MyhomeActivity=new HomeActivity(driver);
        MyhomeActivity.ClickOnHomePageElement(11);
        MyViews=new ViewsActivity(driver);
        MyViews.ClickOnAnyElementOnViewsPage(7);

        dragAndDrop=new Views_DragAndDrop(driver);

    }

    @Test
    public void CheckDraggingIsDoneCorrectly()
    {
        dragAndDrop.DragandDrop();
    }
}
