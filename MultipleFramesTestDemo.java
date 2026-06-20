package com.MultipleFrames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MultipleFramesTestDemo {
	@Test
	public void Frames() throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("file:///C:/Users/Utkarsh.Anand/Downloads/index.html");
		Thread.sleep(1000);
		int totalnoFrames = driver.findElements(By.tagName("iframe")).size();
		System.out.println("Number of frames: " + totalnoFrames);
		
		driver.switchTo().frame("Practise Automation");
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.name("username")).sendKeys("student");
		driver.findElement(By.name("password")).sendKeys("Password123");
		driver.findElement(By.id("submit")).click();
		String title = driver.getTitle();
		System.out.println(title);
		
		driver.navigate().to("file:///C:/Users/Utkarsh.Anand/Downloads/index.html");
		Thread.sleep(5000);
		driver.findElement(By.xpath("/html/body/a")).click();
		driver.navigate().to("https://www.selenium.dev/");
		driver.findElement(By.xpath("//*[@id=\"main_navbar\"]/ul/li[3]/a/span")).click();
		Thread.sleep (5000);
		String title1 = driver.getTitle();
		System.out.println(title1);
		
		

		
	}

}
