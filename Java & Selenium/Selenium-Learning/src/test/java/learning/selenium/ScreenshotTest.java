
package learning.selenium;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ScreenshotTest extends BaseTest {

    @Test
    public void verifyScreenshotCapture() {

        System.out.println("Screenshot test started");

        Assert.fail("Intentional failure to test screenshot capture");
    }
}
