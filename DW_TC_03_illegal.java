package com.example.QA_TESING;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DW_TC_03_illegal {
public static void main(String[] args) {
	WebDriver Test1 = new ChromeDriver();
	Test1.get("file:///Users/pratham/Downloads/QA%20Bank%20%E2%80%93%20Demo%20Banking%20App.html");
	
	WebElement Test_01 = Test1.findElement(By.xpath("//*[@id=\"lid\"]"));
	Test_01.click();
	Test_01.sendKeys("alice@demo.com");
	
	 WebElement Test_001 = Test1.findElement(By.xpath("//*[@id=\"lpw\"]"));
	 Test_001.click();
	 Test_001.sendKeys("Demo@1234");
	 
	 WebElement reg_Signin = Test1.findElement(By.xpath("//*[@id=\"fLogin\"]/button"));
	 reg_Signin.click(); 
	 
	 WebElement DW = Test1.findElement(By.xpath("//*[@id=\"app\"]/div/aside/nav/a[5]"));
	 DW.click();
	 
	 WebElement Deposit = Test1.findElement(By.xpath("//*[@id=\"dAmt\"]"));
	 Deposit.click();
	 Deposit.sendKeys("400");
	 
	 WebElement DButton = Test1.findElement(By.xpath("//*[@id=\"fDep\"]/button"));
	 DButton.click();
	 
	 WebElement Withdraw = Test1.findElement(By.xpath("//*[@id=\"wAmt\"]"));
	 Withdraw.click();
	 Withdraw.sendKeys("400");
	 
	 WebElement WButton = Test1.findElement(By.xpath("//*[@id=\"fWd\"]/button"));
	 WButton.click();
	 
	 
}
}
