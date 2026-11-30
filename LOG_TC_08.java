package com.example.QA_TESING;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LOG_TC_08 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver Register = new ChromeDriver();

		Register.navigate().to("file:///Users/pratham/Downloads/QA%20Bank%20%E2%80%93%20Demo%20Banking%20App.html");

		for (int i = 1; i <= 4; i++) {
			WebElement Acc_No = Register.findElement(By.xpath("//*[@id=\"lid\"]"));
			Acc_No.click();
			Acc_No.clear();
			Acc_No.sendKeys("alice@demo.com");

			WebElement reg_Password = Register.findElement(By.xpath("//*[@id=\"lpw\"]"));
			reg_Password.click();
			reg_Password.clear();

			if (i == 3) {
				// 3rd attempt: valid password
				reg_Password.sendKeys("Demo@1234");
			} else {
				// 1st, 2nd, and 4th attempts: wrong password
				reg_Password.sendKeys("Wrong@123");
			}

			WebElement reg_Signin = Register.findElement(By.xpath("//*[@id=\"fLogin\"]/button"));
			reg_Signin.click();

			Thread.sleep(1000);

			if (i == 3) {
				WebElement logoutBtn = Register.findElement(By.xpath("//*[contains(text(),'Logout') or contains(text(),'Log out')]"));
				logoutBtn.click();
				Thread.sleep(1000);
			}
		}
	}
}
