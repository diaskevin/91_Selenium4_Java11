package POM_project.c_JavaMethods.dotMethod.SelectDropDown;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropDownSelectTypeGetFirstSelected123_Test {

		@Disabled   //no such element: Unable to locate element: {"method":"css selector","selector":"#month"}
		@Test
		public void DD_First_test() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.facebook.com");
		driver.manage().window().maximize();
		
		WebElement month_dropdown = driver.findElement(By.id("month"));

		Select month_dd = new Select(month_dropdown);	
		Thread.sleep(1000);
		
		//Radio button selection output: before & after selection is made
		WebElement selected_value = month_dd.getFirstSelectedOption();
		System.out.println("Before selection selected value is: " +selected_value.getText());
		
		month_dd.selectByIndex(3);
		
		WebElement selected_value1 = month_dd.getFirstSelectedOption();
		System.out.println("After selection selected value is: " +selected_value1.getText());
		
		
		Thread.sleep(1000);
		month_dd.selectByValue("10");
		Thread.sleep(1000);
		month_dd.selectByVisibleText("Aug");
		Thread.sleep(1000);
		
		driver.quit();
	}
}