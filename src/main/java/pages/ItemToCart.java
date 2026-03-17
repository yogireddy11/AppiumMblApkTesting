package pages;

import baseJava.BaseClass;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Set;

public class ItemToCart extends BaseClass {


    public ItemToCart(AndroidDriver driver) {
        super(driver);
    }

    public void addItems() throws InterruptedException {
        waitAndClick("ADD");
        waitAndClick("\uF07A");
        sleep(1500);

        waitAndClick("▼");

        sleep(1000);

        waitAndClick("10:00 am - 12:00 pm");

        sleep(2500);

        scrollToText("CHECKOUT").click();

        sleep(3000);

        scrollToEditTextInstance(5).sendKeys("Balaji Accommodation");

        sleep(1000);

        scrollToEditTextInstance(6).sendKeys("Anjaiah Nagar");

        sleep(1000);

        scrollToEditTextInstance(7).sendKeys("500012");

        sleep(2000);
        try {
            scrollToText("Pay with Paytm").click();
            WebElement paymentTxt = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\" \").instance(1)"));
            System.out.println(paymentTxt.getText());
            sleep(1000);
            scrollToText("PROCEED TO PAY").click();
        }catch (Exception e){
            System.out.println("Payment option isn't found!");
        }

    }

    public void gestures() throws InterruptedException {
        sleep(3000);
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Head Set\"))")).click();

        driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator("new UiSelector().text(\"ADD\")"))).click();
        driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator("new UiSelector().text(\"\uF291\")"))).click();
        driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator("new UiSelector().text(\"▼\")"))).click();
        driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator("new UiSelector().text(\"2:00 pm - 4:00 pm\")"))).click();
        sleep(1000);
        driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"\uF058 CHECKOUT\"))"))).click();
    }

    public void contexts() throws InterruptedException {
        Set<String> contexts = driver.getContextHandles();
        for (String con : contexts) {
            System.out.println(con);
        }
        sleep(2000);
        driver.context("WEBVIEW_stetho_com.google.android.apps.messaging");
    }
}
