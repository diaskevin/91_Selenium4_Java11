//If not running JUnit, can use 'try / finally' so that an exception will still clean up the WebDriver session.

package POM_project.c_JavaMethods.webDriver_JavaLogic;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class try_finally_Test {
	WebDriver driver;
	@Disabled
	@Test
	public void open_test() throws InterruptedException {
			System.setProperty("webdriver.chrome.driver", "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
			driver = new ChromeDriver();

		    try {
				driver.get("https://google.com");
				driver.findElement(By.xpath("//*[@id=\"L2AGLb\"]")).click();   //accept cookies

				WebElement search_Box =  driver.findElement(By.name("q"));
				search_Box.sendKeys("bread");
				Thread.sleep(1000);
				search_Box.clear();
				search_Box.sendKeys("pumkin");

			} catch (InterruptedException e) {
				throw new RuntimeException(e);
			} finally {
				Thread.sleep(1000);
				driver.quit();
		    }
		  }
}