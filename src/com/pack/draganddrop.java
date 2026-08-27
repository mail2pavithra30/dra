package com.pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class draganddrop {

	public static void main(String[] args) throws InterruptedException {

		//System.setProperty("webDriver.chrome.Driver",)
		WebDriver driver = new ChromeDriver();
		
		driver.get("http://demo.guru99.com/test/drag_drop.html");
		
		driver.manage().window().maximize();
		
		WebElement from = driver.findElement(By.xpath("//*[@id=\"g-mainbar\"]/div/div/div/div/div/div/table/tbody/tr/td[1]/h3"));
		
		WebElement  to = driver.findElement(By.xpath("//*[@id=\"bank\"]"));
		
		Actions a = new Actions(driver);
		
		a.dragAndDrop(from,to).build().perform();
		
		Thread.sleep(10000);
		
		WebElement obj5000 = driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		
		Thread.sleep(10000);
		WebElement placehold1=driver.findElement(By.xpath("//*[@id=\"amt7\"]"));
		
		WebElement placehold2= driver.findElement(By.xpath("//*[@id=\"amt8\"]"));
		
		a.dragAndDrop(obj5000,placehold1).build().perform();
		
		Thread.sleep(6000);
		
		a.dragAndDrop(obj5000,placehold2).build().perform();
		Thread.sleep(8000);
		
		WebElement sales =driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));

		WebElement saleplaceholder = driver.findElement(By.xpath("//*[@id=\"loan\"]"));
		
		Thread.sleep(10000);
		
		a.dragAndDrop(sales,saleplaceholder).build().perform();
		
		Thread.sleep(8000);
				
		
	}

}
