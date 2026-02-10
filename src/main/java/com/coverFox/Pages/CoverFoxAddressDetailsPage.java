package com.coverFox.Pages;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFoxAddressDetailsPage {

	@FindBy(xpath = " //input[@placeholder=\"6 Digit Pincode\"]")
	private WebElement pincodeField;

	@FindBy(xpath = " //input[@placeholder=\"Your mobile number\"]")
	private WebElement mobileNumberField;

	@FindBy(xpath = " //div[@class=\"next-btn\"]")
	private WebElement nextButton;
	
	@FindBy(xpath = "//div[contains(text(), 'Please enter a valid pincode ')]")
	private WebElement errorpincode;

	@FindBy(xpath = "//div[contains(text(), 'valid mobile no.')]")
	private WebElement errorMobnumber;

	public CoverFoxAddressDetailsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	

	public void enterPincode(String pincode) throws EncryptedDocumentException, IOException {
		pincodeField.sendKeys(pincode);

		System.out.println("entering pincode... values is " + pincode);
	}

	public void enterMobileNumber(String mobileNumber) throws EncryptedDocumentException, IOException {
		mobileNumberField.sendKeys(mobileNumber);
		System.out.println("entering mobileNumber... Value is " + mobileNumber);
	}

	public void clickOnNextButton() {
		nextButton.click();

		System.out.println("Clicking on Next button on adress DetailsPage");
	}

	public String getpincodeErrormessage() {
		return errorpincode.getText();

	}

	public String getmoberrormessage() {
		return errorMobnumber.getText();
	}

}
