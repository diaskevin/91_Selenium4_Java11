package POM_project.b_BrowserTypes;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Firefox_Browser_Type {
    WebDriver driver;
    @BeforeEach
    public void setup() {
        //System.setProperty("webdriver.gecko.driver", "C:\\qa\\projectShare\\resource\\geckodriver\\geckodriver.exe");
        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe"); //This is the location where you have installed Firefox on your machine
        driver = new FirefoxDriver(options);
    }
    @Disabled
    @Test
    public void browser_firefox() {
        driver.get("https://www.facebook.com");
        String title = driver.getTitle();

        //Junit5 assert
        assertEquals(title, "Facebook");
        System.out.println(title);
    }
    @AfterEach
    public void teardown(){
        driver.quit();
    }
}
