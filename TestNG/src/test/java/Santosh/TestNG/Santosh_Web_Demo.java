package Santosh.TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Santosh_Web_Demo {

	
	
	@Test
	public void m4()
	{
	
		  // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open Google website
        driver.get("https://www.google.com");

        // Maximize browser
        driver.manage().window().maximize();

        // Print page title
        System.out.println("Title: " + driver.getTitle());
        
        System.out.println("Santosh Devganiya");
	}
}
