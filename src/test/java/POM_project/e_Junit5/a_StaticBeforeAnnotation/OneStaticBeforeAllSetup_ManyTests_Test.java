package POM_project.e_Junit5.a_StaticBeforeAnnotation;

import org.hamcrest.CoreMatchers;
import org.hamcrest.MatcherAssert;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OneStaticBeforeAllSetup_ManyTests_Test {
    static WebDriver driver;
    //ERR 'is' requires a library import, but not sure which to pick  (is)
	@BeforeAll
    public static void setup() {
        //System.setProperty("webdriver.chrome.driver",  "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
        System.setProperty("webdriver.chrome.driver",  "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("http://the-internet.herokuapp.com/checkboxes");	
    }
    @Disabled
	@Test
    public void checkboxOption1_test() {
        WebElement checkbox = driver.findElement(By.cssSelector("form input:nth-of-type(2)"));
        System.out.println("test1");
        MatcherAssert.assertThat(checkbox.isDisplayed(), CoreMatchers.is(true));
	}
    @Disabled
	@Test
    public void checkboxOption2_test() {
        WebElement checkbox = driver.findElement(By.cssSelector("form input:nth-of-type(2)"));
        System.out.println("test2");
        MatcherAssert.assertThat(checkbox.isSelected(), CoreMatchers.is(true));
	}
    @Disabled
	@Test
    public void checkboxOption3_test() {
        WebElement checkbox = driver.findElement(By.cssSelector("form input:nth-of-type(2)"));
        System.out.println("test3");
        MatcherAssert.assertThat(checkbox.isEnabled(), CoreMatchers.is(true));
	} 
	 
	@AfterAll
        public static void close() {
        driver.quit();
    }
}