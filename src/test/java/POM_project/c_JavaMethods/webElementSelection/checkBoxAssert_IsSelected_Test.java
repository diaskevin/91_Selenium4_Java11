package POM_project.c_JavaMethods.webElementSelection;


import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

// //ERR 'is' requires a library import, but not sure which to pick (is)
public class checkBoxAssert_IsSelected_Test {
	//ERR 'is' requires a library import, but not sure which to pick (Observe: original import was JUNIT4 i.e. import org.junit.Test;)
	//Rakesh: Can we do something better demonstrate the Java Try/Catch feature

	@Disabled
	@Test
	public void checkboxOption_test() {
		System.setProperty("webdriver.chrome.driver",  "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://the-internet.herokuapp.com/checkboxes");
		WebElement checkbox = driver.findElement(By.cssSelector("form input:nth-of-type(2)"));
		//assertThat(checkbox.isSelected(), is(true));
		assertThat(checkbox.isSelected(), is(true));
		driver.quit();
	}
	} 
