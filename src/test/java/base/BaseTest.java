package base;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import pages.ItemToCart;
import pages.LoginAndRegister;
import pages.LogoutPage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {
    public AndroidDriver driver;
    public WebDriverWait driverWait;
    public JavascriptExecutor js;
    public Properties properties;
    public LoginAndRegister loginAndRegister;
    public ItemToCart toCart;
    public LogoutPage logoutPage;

    @BeforeClass
    public void setupCapabilities() throws MalformedURLException, InterruptedException {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("appium:deviceName", "Android Device");
        capabilities.setCapability("appium:appPackage", "com.flowcomptech.ecommdemo2");
        capabilities.setCapability("appium:appActivity", "com.flowcomptech.ecommdemo2.MainActivity");
        capabilities.setCapability("appium:automationName", "UiAutomator2");
        capabilities.setCapability("appium:noReset", true);
        capabilities.setCapability("appium:ensureWebviewsHavePages", true);
        capabilities.setCapability("appium:nativeWebScreenshot", true);
        capabilities.setCapability("appium:newCommandTimeout", 3600);
        capabilities.setCapability("appium:connectHardwareKeyboard", true);


        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);
        driverWait = new WebDriverWait(driver, Duration.ofSeconds(30));
        js = (JavascriptExecutor) driver;
        loginAndRegister = new LoginAndRegister(driver);
        toCart = new ItemToCart(driver);
        logoutPage = new LogoutPage(driver);
        config();

    }

    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public void config() {
        File file = new File("config.properties");
        properties = new Properties();
        try {
            FileInputStream inputStream = new FileInputStream(file);
            properties.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


}
