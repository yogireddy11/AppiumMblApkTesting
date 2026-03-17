package pages;

import baseJava.BaseClass;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.Map;
import java.util.Set;

public class LogoutPage extends BaseClass {

    public LogoutPage(AndroidDriver driver) {
        super(driver);
    }
    By menuBar = By.xpath("//android.widget.Button[@text=\"\uF20E\"]");
    By logo = By.xpath("//android.widget.Image[@text=\"logo\"]");

    public void logoutPage() throws InterruptedException {
        waitAndClick("\uF20E");
        sleep(2000);
        Set<String> context = driver.getContextHandles();
        for (String getContext : context){
            System.out.println(getContext);
        }

        while(driver.findElements(By.xpath("//android.widget.TextView[@text='Logout']")).size()==0){

            Dimension size = driver.manage().window().getSize();
            int startY = (int)(size.height*0.8);
            int endY = (int)(size.height*0.3);
            int x = size.width/2;

            new TouchAction(driver)
                    .press(PointOption.point(x,startY))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(1)))
                    .moveTo(PointOption.point(x,endY))
                    .release()
                    .perform();
        }
        sleep(1000);
        driver.findElement(By.xpath("//android.widget.TextView[@text='Logout']")).click();
        sleep(4000);

    }

    public boolean verifyLogoutLog(){
        WebElement logoutLog = driver.findElement(logo);
        return logoutLog.isDisplayed();
    }
}
