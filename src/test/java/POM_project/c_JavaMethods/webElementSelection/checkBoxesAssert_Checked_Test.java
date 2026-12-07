package POM_project.c_JavaMethods.webElementSelection;

import org.hamcrest.CoreMatchers;
import org.junit.Test;
import org.junit.jupiter.api.Disabled;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;      ///required for 'is'

public class checkBoxesAssert_Checked_Test {

	@Disabled
	@Test
	public void checkboxOption1_test() {
		System.setProperty("webdriver.chrome.driver",  "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://the-internet.herokuapp.com/checkboxes");
		List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
		driver.get("http://the-internet.herokuapp.com/checkboxes");
		WebElement checkbox = driver.findElement(By.cssSelector("form input:nth-of-type(2)"));
		assertThat(checkbox.getAttribute("checked"), is(not("null")));
		assertThat(checkbox.getAttribute("checked"), CoreMatchers.is("true"));
		driver.quit();
	}
	} 