package Santosh.TestNG;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class ConfigReaderExp {

	
	
	@Test
	public void Config() throws IOException
	{
		
		 Properties prop = new Properties();

	        FileInputStream fis =
	                new FileInputStream("../TestNG/config.Properties");
	    

	        prop.load(fis);

	        String url = prop.getProperty("url");
	        String browser = prop.getProperty("browser");
	        String username = prop.getProperty("username");

	        System.out.println(url);
	        System.out.println(browser);
	        System.out.println(username);
	    }
	}

