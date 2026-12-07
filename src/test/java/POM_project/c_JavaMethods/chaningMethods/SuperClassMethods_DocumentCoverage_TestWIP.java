package POM_project.c_JavaMethods.chaningMethods;

import org.junit.Test;
import org.junit.jupiter.api.Disabled;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebElement;

public class SuperClassMethods_DocumentCoverage_TestWIP {
	@Disabled
	@Test
	public void chainingMethods_test() {
		//System.setProperty("webdriver.chrome.driver", "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.google.com");
		driver.findElement(By.xpath("//*[@id=\"L2AGLb\"]")).click();   //accept cookies
		WebElement searchForm = driver.findElement(By.tagName("form"));
		RemoteWebElement searchBox = (RemoteWebElement) searchForm.findElement(By.name("q"));
		searchBox.sendKeys("webdriver");

		//Method Chaining & Inheritance: How return types unclock sequential calls:
		// 1) findElement returns WebElement, so you can immediately .click
		// 2) tagname <form> returns WebElement, so you can immediately findElement(By.name("q")) to get searchBox
		// 3) RemoteWebElement searchBox = (RemoteWebElement) searchForm.findElement(By.name("q"));  //casting to RemoteWebElement to use sendKeys method

		driver.quit();
	}
}