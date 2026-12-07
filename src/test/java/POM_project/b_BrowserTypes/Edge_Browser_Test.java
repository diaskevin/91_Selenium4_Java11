package POM_project.b_BrowserTypes;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class Edge_Browser_Test {
    WebDriver driver;

    @BeforeEach
    public void setup() {
        System.setProperty("webdriver.edge.driver", "C:\\qa\\projectShare\\resource\\edgeDriver\\msedgedriver.exe");
        driver = new EdgeDriver();
    }
    @Disabled
    @Test
    public void OpenFaceBook_test() throws InterruptedException {
        driver.get("https://www.facebook.com");
        System.out.println(driver.getTitle());

        //Hamcrest matcher
        String title = driver.getTitle();
        assertThat(title, is(("Facebook")));
    }
    @AfterEach
    public void teardown(){
        driver.quit();
    }
}
