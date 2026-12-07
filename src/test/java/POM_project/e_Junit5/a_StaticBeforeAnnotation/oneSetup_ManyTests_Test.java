package POM_project.e_Junit5.a_StaticBeforeAnnotation;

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

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.MatcherAssert.assertThat;

public class oneSetup_ManyTests_Test {
        WebDriver driver;
        // //ERR 'is' requires a library import, but not sure which to pick  (is)
        @Before
        public void setup() {
            System.setProperty("webdriver.chrome.driver",  "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.get("http://the-internet.herokuapp.com/checkboxes");
        }

        @Disabled
        @Test
        public void checkboxOption1_test() {
            WebElement checkbox = driver.findElement(By.cssSelector("form input:nth-of-type(2)"));
            MatcherAssert.assertThat(checkbox.isDisplayed(), CoreMatchers.is(true));
        }

        @Disabled
         @Test
        public void checkboxOption2_test() {
        WebElement checkbox = driver.findElement(By.cssSelector("form input:nth-of-type(2)"));
        MatcherAssert.assertThat(checkbox.isSelected(), CoreMatchers.is(true));
	}
        @Disabled
	    @Test
        public void checkboxOption3_test() {
        WebElement checkbox = driver.findElement(By.cssSelector("form input:nth-of-type(2)"));
        MatcherAssert.assertThat(checkbox.isEnabled(), CoreMatchers.is(true));
	} 
	 
	    @After
        public void close() {
        driver.quit();
    }
}