package POM_project.c_JavaMethods.dotMethod.By;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findElementByXpath_Test {
	@Disabled
	@Test
	public void about_test() {
		//System.setProperty("webdriver.chrome.driver", "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://google.com");
		driver.findElement(By.xpath("//*[@id=\"L2AGLb\"]")).click();   //accept cookies
		
		WebElement about =  driver.findElement(By.xpath("/html/body/div[2]/div[2]/a[1]"));
		
		about.click();
		driver.quit();
	}
}
