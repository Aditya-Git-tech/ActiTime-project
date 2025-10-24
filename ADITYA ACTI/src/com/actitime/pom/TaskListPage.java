package com.actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TaskListPage {
	@FindBy(xpath = "//div[text()='Add New']")
	private WebElement addNewBtn;
	@FindBy(xpath = "//div[text()='+ New Customer']")
	private WebElement newCustomerBtn;
	@FindBy(xpath = "customerLightBox_nameField")
	private WebElement custNameTbx;
	@FindBy(id = "customerLightBox_descriptionField")
	private WebElement custDescTbx;
	@FindBy(id = "customerLightBox_customerSelectorPlaceHolder")
	private WebElement existingCustomerDropdown;
	@FindBy(linkText = "Our Company")
	private WebElement ourCompanyLink;
	@FindBy(xpath = "//span[text()=Create Customer")
	private WebElement createCustomerButton;
	@FindBy(className = "innerHtml")
	private WebElement confirmationMsg;
	public TaskListPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getAddNewBtn() {
		return addNewBtn;
	}
	public WebElement getNewCustomerBtn() {
		return newCustomerBtn;
	}
	public WebElement getCustNameTbx() {
		return custNameTbx;
	}
	public WebElement getCustDescTbx() {
		return custDescTbx;
	}
	public WebElement getExistingCustomerDropdown() {
		return existingCustomerDropdown;
	}
	public WebElement getOurCompanyLink() {
		return ourCompanyLink;
	}
	public WebElement getCreateCustomerButton() {
		return createCustomerButton;
	}
	public WebElement getConfirmationMsg() {
		return confirmationMsg;
	}
	}
	


