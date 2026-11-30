package com.example.QA_TESING;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class REG_TC_09 {
	public static void main(String[] args) {
		WebDriver Acc = new ChromeDriver();
		Acc.get("file:///Users/pratham/Downloads/QA%20Bank%20%E2%80%93%20Demo%20Banking%20App.html");

		WebElement Open = Acc.findElement(By.xpath("//*[@id=\"app\"]/div/div/div[2]/div[3]/a[2]"));
		Open.click();

		WebElement Name = Acc.findElement(By.xpath("//*[@id=\"name\"]"));
		Name.click();
		Name.sendKeys("Pratham");
		Name.sendKeys(Keys.ENTER); 

		WebElement Email = Acc.findElement(By.xpath("//*[@id=\"email\"]"));
		Email.click();
		Email.sendKeys("pratham@gmail.com");
		Email.sendKeys(Keys.ENTER); 
		WebElement Phoneno = Acc.findElement(By.xpath("//*[@id=\"phone\"]"));
		Phoneno.click();
		Phoneno.sendKeys("9675623876");
		Phoneno.sendKeys(Keys.ENTER); 

		WebElement Date = Acc.findElement(By.xpath("//*[@id=\"dob\"]"));
		Date.click();
		Date.sendKeys("11072004");
		Date.sendKeys(Keys.ENTER); 

		WebElement Add = Acc.findElement(By.xpath("//*[@id=\"addr\"]"));
		Add.click();
		Add.sendKeys("Building Number: B-715 Street Name: MG Road Street Address UB City Mall, Vittal Mallya Road Apartment");
		Add.sendKeys(Keys.ENTER); 
		
		WebElement Type = Acc.findElement(By.xpath("//*[@id=\"type\"]"));
		Type.click();
		Type.sendKeys("Current");
		Type.sendKeys(Keys.ENTER); 
 
		WebElement Dep = Acc.findElement(By.xpath("//*[@id=\"dep\"]"));
		Dep.click();
		Dep.sendKeys("1000");
		Dep.sendKeys(Keys.ENTER); 

		WebElement Pass = Acc.findElement(By.cssSelector("#pw"));
		Pass.click();
		Pass.sendKeys("BankTest@2026"); 
		Pass.sendKeys(Keys.ENTER); 

		
		WebElement Pass2 = Acc.findElement(By.xpath("//*[@id=\"pw2\"]"));
		Pass2.click();
		Pass2.sendKeys("BankTest@2026"); 
		Pass2.sendKeys(Keys.ENTER); 
		
		WebElement CreateAcc = Acc.findElement(By.xpath("/html/body/div/div/div/div[2]/form/button"));
		CreateAcc.click();
	}

}
