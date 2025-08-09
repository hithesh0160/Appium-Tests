import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URL;

public class SearchInstamart {

    private AndroidDriver<MobileElement> driver;

    @BeforeClass
    public void setUp() throws Exception {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
        caps.setCapability(MobileCapabilityType.DEVICE_NAME, "Android Emulator");
        caps.setCapability(MobileCapabilityType.APP, System.getProperty("user.dir") + "/apks/swiggy.apk"); // Update path as needed
        caps.setCapability(MobileCapabilityType.AUTOMATION_NAME, "UiAutomator2");

        driver = new AndroidDriver<>(new URL("http://localhost:4723/wd/hub"), caps);
    }

    @Test
    public void openSwiggyAndClickInstamart() throws InterruptedException {
        // Wait for app to load (use better waits in production)
        Thread.sleep(5000);

        // Find and click the Insta Mart button (update resource-id/xpath as per your app)
        MobileElement instamartBtn = driver.findElementByXPath("//android.widget.TextView[@text='Insta Mart']");
        instamartBtn.click();

        // Optionally, add assertions here to verify navigation
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
