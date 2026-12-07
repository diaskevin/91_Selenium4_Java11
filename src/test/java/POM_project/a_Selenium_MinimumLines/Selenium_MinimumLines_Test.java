package POM_project.a_Selenium_MinimumLines;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Selenium_MinimumLines_Test {
	WebDriver driver;
	@Test
	public void openGoogle_test() {
		// System.setProperty("webdriver.chrome.driver", "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://BBC.co.uk");

		assertEquals(driver.getTitle(), "BBC - Home");
		System.out.println(driver.getTitle());

		driver.quit();
	}
}