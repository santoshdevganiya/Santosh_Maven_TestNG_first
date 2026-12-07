package Santosh.TestNG;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class MyClass1 {

	
	@Parameters({"username","password"})
	@Test
	public void m1(String username,String password)
	{
		System.out.println(username);
		System.out.println(password);
		System.out.println("M1 Methods");
	}
	
	@Test
	public void m2()
	{
		
		System.out.println("M2 Methods");
	}
	
	@Test
	public void m3()
	{
		Assert.assertTrue(false);
		System.out.println("M3 Methods");
	}
}



