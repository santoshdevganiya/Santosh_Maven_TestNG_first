package Santosh.TestNG;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class Downloadfile_Exp {

	
	
	
	@Test
	public void DownloadFile() throws InterruptedException
	{
		
		
		String downloadPath = "C:\\Users\\Dell\\Desktop\\dsadas";

		ChromeOptions options = new ChromeOptions();

		Map<String, Object> prefs = new HashMap<>();
		prefs.put("download.default_directory", downloadPath);
		prefs.put("download.prompt_for_download", false);

		options.setExperimentalOption("prefs", prefs);

		WebDriver driver = new ChromeDriver(options);

		driver.get("https://the-internet.herokuapp.com/download");

		driver.findElement(By.linkText("some-file.txt")).click();
		
		
		  // Wait for download
        Thread.sleep(3000);

        // Verify file
        File file = new File(downloadPath + "\\" + "some-file.txt");

        if (file.exists()) {
            System.out.println("PASS: File downloaded successfully");
        } else {
            System.out.println("FAIL: File not downloaded");
        }

        driver.quit();
		
	}
}
