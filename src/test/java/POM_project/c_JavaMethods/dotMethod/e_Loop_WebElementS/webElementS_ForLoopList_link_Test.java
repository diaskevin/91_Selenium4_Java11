package POM_project.c_JavaMethods.dotMethod.e_Loop_WebElementS;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class webElementS_ForLoopList_link_Test {
    @Disabled
    @Test
    public void WebElementsList_test() {
        System.setProperty("webdriver.chrome.driver", "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("http://www.google.com");
            // Get all the elements available with tag name of 'anchor links'
            List<WebElement> lotsOfelements = driver.findElements(By.tagName("a"));
            for (WebElement element : lotsOfelements) {
                System.out.println("Paragraph text:" + element.getText());
            }

        }

        catch(Exception e) {System.out.println(e);
        }

        finally {
            driver.quit();
        }
    }
}
