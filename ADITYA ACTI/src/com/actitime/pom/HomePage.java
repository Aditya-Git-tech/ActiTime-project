package com.actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(linkText = "TASKS")
	private WebElement taskslink;
	@FindBy(id="Logout link")
	private WebElement logoutlink;
	@FindBy(linkText = "USERS")
	private WebElement userslink;
	public HomePage(WebDriver driver) {
		// TODO Auto-generated constructor stub
	}
	public void Homepage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		
	}
	public void settasks() {
		taskslink.click();
	}
	public void setlogout() {
		logoutlink.click();
	}
	public void setUsers() {
		userslink.click();
	}

}
