package VIBE_project;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class Peanut_Google_Test {

// VIBE code generation
// Prompting: // create a selenium test that opens google and searches for cheese.
// Iteratively guiding it, rather than manually writing most of the code yourself.
// GitHub Copilot create this code to test Copilot install.
// Microsoft Copilot used to iteratively add:
// Implicit Waits, Cookie accept, assert on Captcha

//ANOTHER THING TO TRY:
//"Create a Selenium Page Object for a login page with username, password and login button."
//	The AI generates the code, you test it, then respond:
//			"Add explicit waits."
//			"Convert to TestNG."
//			"Handle login failures."
	//Become more of a reviewer, architect and test driver than someone typing every line
	// Never commit AI-generated code that you couldn't explain in a code review.
	//In your world, vibe coding is particularly useful for:
//Also try:
	//Generating Selenium page objects.
	//Creating TestNG/JUnit tests.
	//Writing Playwright scripts.
	//Building REST API tests.
	//Creating GitHub Actions workflows.
	//Producing test data and mocks.
	//Generating documentation and test cases.
// The skill is shifting from "Can I write Java?" to "Can I correctly direct, validate and govern AI-generated Java?"
// That's why it's less about coding ability and more about:
		// prompt engineering,
		// AI-assisted development,
		// agentic workflows,
		// MCP,
		// and governance of AI-generated software.

	@Test
	public void searchesGoogleForPeanuts() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		try {
			driver.get("https://www.google.com");


			// Accept cookies if displayed
			try {
				WebElement acceptButton =
						driver.findElement(By.xpath("//button//*[contains(text(),'Accept all')]"));

				acceptButton.click();
			}
			catch (Exception e) {
				System.out.println("Cookie banner not displayed");
			}


			WebElement searchBox = wait.until(webDriver -> webDriver.findElements(By.name("q"))
					.stream()
					.filter(element -> element.isDisplayed() && element.isEnabled())
					.findFirst()
					.orElse(null));
			searchBox.sendKeys("peanuts", Keys.ENTER);

			//Anti-Bot detection triggers a CAPTCHA page, so assert URL text of "sorry"
			assertTrue(
					driver.getCurrentUrl().toLowerCase().contains("sorry"),
					"Expected Google CAPTCHA URL."
			);

		} finally {
			driver.quit();
		}
	}
}