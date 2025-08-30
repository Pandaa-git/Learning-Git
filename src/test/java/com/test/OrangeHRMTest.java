package com.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OrangeHRMTest 
{
	ChromeDriver driver;
	
	@Test(priority = 1)
	public void login() throws InterruptedException
	{
		driver =new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		
		driver.findElement(By.name("password")).sendKeys("admin123");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
	}
	
	@Test(priority = 2)
	public void searchLeave() throws InterruptedException
	{
		Thread.sleep(5000);
		
		driver.findElement(By.linkText("Leave")).click();
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("Rehan Khan");
	}
		
	
	
	@Test(priority = 3)
	public void logout() throws InterruptedException
	{
		Thread.sleep(5000);
		
		 driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")).click();
		 
		 Thread.sleep(5000);
		 
		 driver.findElement(By.linkText("Logout")).click();
		 
	}

}

