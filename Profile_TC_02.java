package com.example.QA_TESING;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Profile_TC_02 {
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
	 
	 WebElement Profile = Test1.findElement(By.xpath("//*[@id=\"app\"]/div/aside/nav/a[6]"));
	 Profile.click();
	 
	 WebElement Address = Test1.findElement(By.xpath("//*[@id=\"paddr\"]"));
	 Address.click();
	 Address.sendKeys("jhihf;djfkiwdbldhflidhludwbfojdbfwjbfjwdbdwibubcubwelCJbcliejubclijvblwijvbldbcljdwbvcliudcljdbclidgbcludjbcjbcibecjdbcjwdbcluwdbc;dubclwbejbdwvjbdwvjbdlvbsdjbvsdbvhbsdjvbsdjvb dsljkvbdsljvbsd.kjvbdljvbdlivbd vijhdfbvljdbvdjkbvldfjbvljdbvfjsfdbv;sdiuhf;sdonfds;jfnbsdoufh;wOFNLRJBVPRHV;ONF;OJAFSDHV;PISDHFRWINFGRW;NGUNPF;VIFNVNILJBV;NDFVAEN");
	 
}
}
