package com.example.QA_TESING;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FT_TC_01 {
	public static void main(String[] args) throws InterruptedException {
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
		 
		 WebElement Click_FundTransfer = Test1.findElement(By.xpath("//*[@id=\"app\"]/div/aside/nav/a[2]"));
		 Click_FundTransfer.click();
		 
		 WebElement mail = Test1.findElement(By.xpath("//*[@id=\"to\"]"));
		 mail.click();
		 mail.sendKeys("bob@demo.com");
		 
		 WebElement amount = Test1.findElement(By.xpath("//*[@id=\"tAmt\"]"));
		 amount.click();
		 amount.sendKeys("5000");
		 
		 WebElement remark = Test1.findElement(By.xpath("//*[@id=\"rmk\"]"));
		 remark.click();
		 remark.sendKeys("Pay");
		 
		 WebElement transfer = Test1.findElement(By.xpath("//*[@id=\"fTx\"]/button"));
		 transfer.click();
		 
		 Thread.sleep(5000);		
		 
		 WebElement cnf = Test1.findElement(By.xpath("//*[@id=\"cy\"]"));
		 cnf.click();
		 
		 Thread.sleep(7000);		



	}

}
