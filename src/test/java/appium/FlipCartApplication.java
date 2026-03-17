package appium;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import java.util.Set;

public class FlipCartApplication {
    AndroidDriver driver;

    @BeforeClass
    public void browserLaunch() throws MalformedURLException {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("appium:deviceName", "b5dfceaf");
        capabilities.setCapability("appium:appPackage", "com.flipkart.android");
        capabilities.setCapability("appium:appActivity", "com.flipkart.android.activity.HomeFragmentHolderActivity");
        capabilities.setCapability("appium:noReset", true);
        capabilities.setCapability("appium:automationName", "UIAutomator2");
        capabilities.setCapability("appium:ensureWebviewsHavePages", true);
        capabilities.setCapability("appium:nativeWebScreenshot", true);
        capabilities.setCapability("appium:newCommandTimeout", 3600);
        capabilities.setCapability("appium:connectHardwareKeyboard", true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);
    }

    @Test
    public void context() throws InterruptedException {
        sleep(5000);
        System.out.println(driver.getCurrentPackage());
        Set<String> contexts = driver.getContextHandles();
        for (String con : contexts){
            System.out.println(con);
        }
    }

    @Test(enabled = false)
    public void firstTest() throws InterruptedException {

        sleep(5000);
        System.out.println(driver.getCurrentPackage());

        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Mobiles\").instance(1)")).click();
        sleep(1500);
        WebElement iphoneSec = driver.findElement(AppiumBy.accessibilityId(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().description(\"iPhone \"))"
        ));
        iphoneSec.click();
        sleep(1500);

        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(1)")).click();
        sleep(1000);

        WebElement items = driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.view.ViewGroup\").instance(26)"
                )
        );
        driver.executeScript("mobile: swipeGesture", Map.of(
                "elementId", ((RemoteWebElement) items).getId(),
                "direction", "left",
                "percent", 0.75
        ));

        driver.findElement(
                AppiumBy.androidUIAutomator("new UiSelector().text(\"Buy now\")")
        ).click();

    }
    private WebElement scrollToElementWithText(String text) {

        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))"
                                + ".scrollIntoView(new UiSelector().text(\"" + text + "\"))"
                )
        );
    }
    private WebElement scrollToElementWithClass(String className, int num) {

        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))"
                                + ".scrollIntoView(new UiSelector().className(\"" + className + "\").instance(" + num + "))"
                )
        );
    }

    private void sleep(int num) throws InterruptedException {
        Thread.sleep(num);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            System.out.println("Application quiting!! ");
            //driver.quit();
        }
    }
}
