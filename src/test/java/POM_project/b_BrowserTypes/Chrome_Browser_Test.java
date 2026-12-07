package POM_project.b_BrowserTypes;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Chrome_Browser_Test {
	WebDriver driver;
	@BeforeEach
	public void setup() {
		//System.setProperty("webdriver.chrome.driver", "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
		driver = new ChromeDriver();
	}
	@Disabled
	@Test
	public void OpenFaceBook_test() throws InterruptedException {
		driver.get("https://www.facebook.com");

		//Junit5 assert
		String title = driver.getTitle();
		assertEquals(title, "Facebook");
		System.out.println("Title = " +title);
		}
	@AfterEach
	public void teardown(){
		driver.quit();
			}
	}