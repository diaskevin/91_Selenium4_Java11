package POM_project.e_Junit5.b_Tests;

import org.hamcrest.CoreMatchers;
import org.hamcrest.MatcherAssert;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.Disabled;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class oneSetupOne_Test {
    WebDriver driver;

	@Before
    public void setup() {
        System.setProperty("webdriver.chrome.driver",  "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("http://the-internet.herokuapp.com/checkboxes");	
    }
	@Disabled
	@Test
    public void checkboxOption_test() {
        WebElement checkbox = driver.findElement(By.cssSelector("form input:nth-of-type(2)"));
        MatcherAssert.assertThat(checkbox.isSelected(), CoreMatchers.is(true));
	} 
      @After
        public void close() {
        driver.quit();
    }
}