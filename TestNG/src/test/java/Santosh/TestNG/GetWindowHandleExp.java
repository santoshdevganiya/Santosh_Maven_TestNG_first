package Santosh.TestNG;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GetWindowHandleExp {

	
	@Test
	public void WidnowHandle() throws InterruptedException
	{

        // Launch browser
        WebDriver driver = new ChromeDriver();

        // Open URL
        driver.get("https://google.com");
        driver.manage().window().maximize();
        // Store parent window ID
        
        String parentWindow = driver.getWindowHandle();

        
        Thread.sleep(2000);
        // Open second tab
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.facebook.com");

        // Open third tab
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.wikipedia.org");

        // Get all window IDs
        Set<String> allWindows = driver.getWindowHandles();

        // Switch to child window
        for (String window : allWindows) {

            if (!window.equals(parentWindow)) {

                driver.switchTo().window(window);
               // break;
                // Print child window title
                System.out.println("Child Window Title: " + driver.getTitle());
                // Close child window
                driver.close();
            }
        }

      
      

        // Switch back to parent window
        driver.switchTo().window(parentWindow);

        // Print parent window title
        System.out.println("Parent Window Title: " + driver.getTitle());

        // Close browser
       // driver.quit();
		driver.close();
	}
}
