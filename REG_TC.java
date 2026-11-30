package com.example.QA_TESING;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class REG_TC {
@SuppressWarnings("unused")
public static void main(String[] args) {
	
	WebDriver Register = new ChromeDriver();
//	Register.get("file:///Users/pratham/Downloads/QA%20Bank%20%E2%80%93%20Demo%20Banking%20App.html");
	
	Register.navigate().to("file:///Users/pratham/Downloads/QA%20Bank%20%E2%80%93%20Demo%20Banking%20App.html");
	
	//get.currentUrl Retrieve the URL in Console.
	String currentUrl = Register.getCurrentUrl();
    System.out.println("Page URL is: " + currentUrl);
	
    // Retrieve the page title.
	String pageTitle = Register.getTitle();
    System.out.println("Page title is: " + pageTitle);
    
//    //String GetSource of the web page
//    String pageSource = Register.getPageSource();
//    System.out.println("Page title is: " + pageSource);
    
    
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
 
	System.out.println("IS Working");
 }
}
