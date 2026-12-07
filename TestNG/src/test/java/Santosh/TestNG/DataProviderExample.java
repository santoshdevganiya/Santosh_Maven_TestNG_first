package Santosh.TestNG;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
public class DataProviderExample {

	
	
	@Test(dataProvider = "dp")
	public void DataProvider(String Name,String Pass)
	{
        System.out.println(Name + "---- " +Pass);		
        System.out.println("-----------------");	
		
	}
	
	@DataProvider
	public Object[][] dp() 
	{
		
		Object[][] Login= {
			
				{"Santosh","Santosh@123"},
				{"Sagar","Sagar@123"},
				{"Ketan","Ketan@123"},
				{"Jisha","Jisha@123"}
				
				
		};
		return Login;
}
}
	