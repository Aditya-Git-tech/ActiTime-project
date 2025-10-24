package com.actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(id="username")
	private WebElement unTbx;
	@FindBy(name="pwd")
	private WebElement pwdTbx;
	@FindBy(xpath = "//div[text()='Login']")
	private WebElement loginBtn;
	
	
	public LoginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
	}
	public void Loginpage(WebDriver driver) {
	  PageFactory.initElements(driver, this);
	}
	public void login(String un,String pwd) {
		unTbx.sendKeys(un);
		pwdTbx.sendKeys(pwd);
		loginBtn.click();
	}

}
