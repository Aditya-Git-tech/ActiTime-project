package com.actitime.generic;

import java.time.Duration;

import org.bouncycastle.math.ec.ECCurve.Fp;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.actitime.pom.HomePage;
import com.actitime.pom.LoginPage;

public class Baseclass {
	public static WebDriver driver;
	
	
	@BeforeTest
	public void openbrowser() { 
	    driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String url=  f.readPropertyData("url");
		driver.get(url);
		//driver.get("http://localhost/login.do");
		
	}
	@BeforeMethod
	public void login() {
		LoginPage l=new LoginPage(driver);
		String un=f.readPropertyData("un");
		String pwd=f.readPropertyData("pwd");
		l.login(un, pwd);
		
		//driver.findElement(By.id("username")).sendKeys("admin");
		//driver.findElement(By.name("pwd")).sendKeys("manager");
		//driver.findElement(By.xpath("//div[text()='Login ']")).click();
		
	}
	@AfterMethod
	public void logout() {
		HomePage h=new HomePage(driver);
		h.setlogout();
		//driver.findElement(By.id("logoutLink")).click();

		
	}
	@AfterTest
	public void closeBrowser() {
		driver.quit();
		
	}

}
