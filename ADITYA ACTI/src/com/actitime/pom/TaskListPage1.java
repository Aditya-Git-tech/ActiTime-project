package com.actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TaskListPage1 {
	@FindBy(xpath = "//input[@placeholder=\\\"Start typing name ...\\\"]")
	private WebElement searchBox;
	@FindBy(xpath = "//span[@class='highlightToken']/../../div[@class='editButton available']")
	private WebElement settingsBtn;
	@FindBy(xpath = "//div[contains@class,'edit_customer_ sliding_panel']//div[text()='ACTIONS']")
	private WebElement ActionsBtn;
	@FindBy(xpath = "//div[contains@class,'edit_customer_sliding_panel ']//div[text()='Delete']")
	private WebElement DeleteBtn;
	@FindBy(xpath = "customerPanel_deleteConfirm_submitTitle")
	private WebElement DeletePermBtn;
	@FindBy(className="innerHtml")
	private WebElement confirmationmsg;
	public TaskListPage1(WebDriver driver) {
		// TODO Auto-generated constructor stub
	}
	public void TaskListPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getSearchBox() {
		return searchBox;
	}
	public WebElement getSettingsBtn() {
		return settingsBtn;
	}
	public WebElement getActionsBtn() {
		return ActionsBtn;
	}
	public WebElement getDeleteBtn() {
		return DeleteBtn;
	}
	public WebElement getDeletePermBtn() {
		return DeletePermBtn;
	}
	public WebElement getConfirmationmsg() {
		return confirmationmsg;
	}
	
	}
	
	


