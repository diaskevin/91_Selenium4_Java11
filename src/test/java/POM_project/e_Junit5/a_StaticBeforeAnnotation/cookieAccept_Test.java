package POM_project.e_Junit5.a_StaticBeforeAnnotation;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;

public class cookieAccept_Test {

    WebDriver driver;
    // //ERR 'is' requires a library import, but not sure which to pick  (is)
    @BeforeEach
    public void setup() {
        System.setProperty("webdriver.chrome.driver",  "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("http://the-internet.herokuapp.com/checkboxes");
    }
    @Disabled
    @Test
        public void google_accept_test() {
        driver.get("https://google.com");
        driver.findElement(By.xpath("//*[@id=\"L2AGLb\"]")).click();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        String url = driver.getTitle();
        System.out.println(url);
        //Assert.assertEquals(url ,"G   oogle");
    }
    @AfterEach
    public void close() {
        driver.quit();
    }

}
