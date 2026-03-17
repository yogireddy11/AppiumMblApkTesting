package baseJava;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaseClass {
        public AndroidDriver driver;
        public WebDriverWait driverWait;
        public JavascriptExecutor executor;
        public BaseClass(AndroidDriver driver){
            this.driver=driver;
            driverWait = new WebDriverWait(driver, Duration.ofSeconds(10));
            executor = (JavascriptExecutor) driver;
        }
    // Wait for element and click
    public void waitAndClick(String text) {
        driverWait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().text(\"" + text + "\")")
        )).click();
    }
    // Wait for element and send keys
    public void waitAndSendKeysByInstance(int instance, String value) {
        WebElement element = driverWait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(" + instance + ")"
                )
        ));
        element.sendKeys(value);
    }
    // Scroll to element using text
    public WebElement scrollToText(String text) {
        return driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))"
                        + ".scrollIntoView(new UiSelector().textContains(\"" + text + "\"))"
        ));
    }

    // Scroll to EditText by instance
    public WebElement scrollToEditTextInstance(int instance) {
        return driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))"
                        + ".scrollIntoView(new UiSelector().className(\"android.widget.EditText\").instance(" + instance + "))"
        ));
    }

    protected void sleep(int num) throws InterruptedException {
        Thread.sleep(num);
    }
}
