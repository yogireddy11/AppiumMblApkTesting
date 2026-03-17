package pages;

import baseJava.BaseClass;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.touch.offset.PointOption;
import org.apache.logging.log4j.plugins.util.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginAndRegister extends BaseClass {


    public LoginAndRegister(AndroidDriver driver) {
        super(driver);
    }

    By registerBtn = AppiumBy.androidUIAutomator("new UiSelector().text(\"\uF234 REGISTER \")");

    public void registerPage() throws InterruptedException {
        sleep(3000);
        System.out.println(driver.getCurrentPackage());

        driverWait.until(ExpectedConditions.elementToBeClickable(registerBtn)).click();
        sleep(1000);
        driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(
                "new UiSelector().className(\"android.view.View\").instance(8)"))).click();
        sleep(1000);
        driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"Hyderabad\")"))).click();
        WebElement fullName = driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(
                "new UiSelector().className(\"android.widget.EditText\").instance(0)")));
        fullName.sendKeys("Ojas Ghambeera");
        WebElement mblNum = driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(
                "new UiSelector().className(\"android.widget.EditText\").instance(1)")));
        mblNum.sendKeys("");
        WebElement email = driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(
                "new UiSelector().className(\"android.widget.EditText\").instance(2)")));
        email.sendKeys("ojas1223@gmail.com");
        WebElement password = driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(
                "new UiSelector().className(\"android.widget.EditText\").instance(3)")));
        password.sendKeys("Ojas@123");
        WebElement confirmPass = driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(
                "new UiSelector().className(\"android.widget.EditText\").instance(4)")));
        confirmPass.sendKeys("Ojas@123");
        WebElement conditionsRadioBtn = driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(
                "new UiSelector().resourceId(\"TC\")")));
        Point location = conditionsRadioBtn.getLocation();

        new TouchAction<>(driver).tap(PointOption.point(location)).perform();
        sleep(1000);
        System.out.println("Selected: " + conditionsRadioBtn.isSelected());

        WebElement registerBtn = driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"REGISTER\")")));
        if (registerBtn.isEnabled()) {
            registerBtn.click();
        } else {
            System.out.println("Required field is missing!");
        }
        sleep(5500);
        WebElement verificationCode = driver.findElement(By.xpath(
                "//android.webkit.WebView[@text=\"login\"]/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[9]/android.widget.EditText"));
        verificationCode.click();
        sleep(1500);
        verificationCode.sendKeys("123456");
        WebElement submitBtn = driverWait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"SUBMIT\")")));
        submitBtn.click();
        sleep(1500);
        System.out.println(driver.getCurrentPackage());
    }

    By loginPage = AppiumBy.androidUIAutomator("new UiSelector().text(\"\uF090 LOGIN \")");
    By emailField = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(0)");
    By  passField = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(1)");
    By loginBtn = AppiumBy.androidUIAutomator("new UiSelector().text(\"\uF090 LOGIN\")");
    By logo = By.xpath("//android.widget.Image[@text=\"logo\"]");


    public void setLoginPage(String email, String pass) throws InterruptedException {
        driverWait.until(ExpectedConditions.elementToBeClickable(loginPage)).click();
        driverWait.until(ExpectedConditions.elementToBeClickable(emailField)).sendKeys(email);
        driverWait.until(ExpectedConditions.elementToBeClickable(passField)).sendKeys(pass);
        driverWait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
        sleep(5000);

    }
    public boolean dashboardPresent(){
        WebElement homeLogo = driver.findElement(logo);
        driverWait.until(ExpectedConditions.visibilityOf(homeLogo));
        return homeLogo.isDisplayed();
    }


}
