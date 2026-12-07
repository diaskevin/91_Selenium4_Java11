package POM_project.f_Lambda;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webElements_on_a_page_Test {
    WebDriver driver;

    @BeforeEach
    public void checkDesireCap() {
        System.setProperty("webdriver.chrome.driver", "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
        driver = new ChromeDriver();
    }
    @Disabled
    @Test
    public void webElementCollection_test() {

        try {
            driver.get("http://www.google.com");
            // Get all the elements available with tag name of 'div'
            List<WebElement> lotsOfelements = driver.findElements(By.tagName("div"));
            for (WebElement element : lotsOfelements) {
                System.out.println("Paragraph text:" + element.getText());
            }

        } catch (Exception e) {
            System.out.println(e);
        } finally {
            driver.quit();
        }
    }

}