package com.example.QA_TESING;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LOG_TC_01 {
	public static void main(String[] args) {
		
		WebDriver Register = new ChromeDriver();
		
		Register.navigate().to("file:///Users/pratham/Downloads/QA%20Bank%20%E2%80%93%20Demo%20Banking%20App.html");
		
	    // Locate by xpath
	    WebElement reg_mail = Register.findElement(By.xpath("//*[@id=\"lid\"]"));
	    reg_mail.click();
	    reg_mail.sendKeys("alice@demo.com");
	    
	    // Locate by xpath
	    WebElement reg_Password = Register.findElement(By.xpath("//*[@id=\"lpw\"]"));
	    reg_Password.click();
	    reg_Password.sendKeys("Demo@1234");
	    
	    WebElement reg_Signin = Register.findElement(By.xpath("//*[@id=\"fLogin\"]/button"));
	    reg_Signin.click();    
	 
	}

}
