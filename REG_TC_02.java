//Verify all mandatory fields show validation when left blank

package com.example.QA_TESING;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class REG_TC_02 {
public static void main(String[] args) {
	WebDriver Acc = new ChromeDriver();
	Acc.get("file:///Users/pratham/Downloads/QA%20Bank%20%E2%80%93%20Demo%20Banking%20App.html");

	WebElement Open = Acc.findElement(By.xpath("//*[@id=\"app\"]/div/div/div[2]/div[3]/a[2]"));
	Open.click();

	WebElement Name = Acc.findElement(By.xpath("//*[@id=\"name\"]"));
	Name.click();
	Name.sendKeys("");
	Name.sendKeys(Keys.ENTER); 

	WebElement Email = Acc.findElement(By.xpath("//*[@id=\"email\"]"));
	Email.click();
	Email.sendKeys("");
	Email.sendKeys(Keys.ENTER); 
	
	WebElement Phoneno = Acc.findElement(By.xpath("//*[@id=\"phone\"]"));
	Phoneno.click();
	Phoneno.sendKeys("");
	Phoneno.sendKeys(Keys.ENTER); 

	WebElement Date = Acc.findElement(By.xpath("//*[@id=\"dob\"]"));
	Date.click();
	Date.sendKeys("");
	Date.sendKeys(Keys.ENTER); 

	WebElement Add = Acc.findElement(By.xpath("//*[@id=\"addr\"]"));
	Add.click();
	Add.sendKeys("");
	Add.sendKeys(Keys.ENTER); 

	WebElement Dep = Acc.findElement(By.xpath("//*[@id=\"dep\"]"));
	Dep.click();
	Dep.sendKeys("");
	Dep.sendKeys(Keys.ENTER); 

	WebElement Pass = Acc.findElement(By.cssSelector("#pw"));
	Pass.click();
	Pass.sendKeys(""); 
	Pass.sendKeys(Keys.ENTER); 

	
	WebElement Pass2 = Acc.findElement(By.xpath("//*[@id=\"pw2\"]"));
	Pass2.click();
	Pass2.sendKeys(""); 
	Pass2.sendKeys(Keys.ENTER); 
	
	WebElement CreateAcc = Acc.findElement(By.xpath("/html/body/div/div/div/div[2]/form/button"));
	CreateAcc.click();
	
}
}
