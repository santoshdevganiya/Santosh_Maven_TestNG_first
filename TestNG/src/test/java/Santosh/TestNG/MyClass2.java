package Santosh.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class MyClass2 {

	
	
	@Test
	public void m4()
	{
		
		System.out.println("M4 Methods MyClass2");
	}
	
	@Test
	public void m5()
	{
		
		System.out.println("M5 Methods MyClass2");
	}
	
	@Test
	public void m6()
	{
		Assert.assertTrue(false);
		System.out.println("M6 Methods MyClass2");
	}	
}
