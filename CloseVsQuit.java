package tutorials.ninja.register;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseVsQuit {
	public static void main(String[] args) {
		// Set up WebDriver
		WebDriver driver = new ChromeDriver();

		// Open first tab
		driver.get("https://www.google.com");

		// Open second tab
		driver.switchTo().newWindow(org.openqa.selenium.WindowType.TAB);
		driver.get("https://www.bing.com");

		// Close current tab (Bing)
		driver.close();

		// Switch back to first tab (Google)
		// Note: You need to store window handles if you want to switch back

		// Quit entire browser session
		driver.quit();
	}
}
