package POM_project.c_JavaMethods.returnDriver;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

//IDEALLY MOVE TO CHAPTER03
public class returnChromeDriver_Test {
WebDriver driver;
	
	@BeforeEach
	public void setup() throws Exception {
		System.setProperty("webdriver.chrome.driver",  "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
		driver = getChromeDriver();
	}

	public WebDriver getChromeDriver() {
		//ChromeOptions chromeOptions = new ChromeOptions();
		//chromeOptions.addArguments("--start-maximized");
		//chromeOptions.addArguments("--remote-allow-origins=*");
		//driver = new ChromeDriver(chromeOptions);
		driver = new ChromeDriver();
		return driver;
	}
	
	@AfterEach
	public void tearDown() throws Exception {
		driver.quit();
	}
	
	@Test
	public void open_test() throws InterruptedException {
		driver.get("http://Amazon.com");
		}
	}