package com.coverFox.Pages;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.coverFox.utils.Utility;

public class CoverFoxMemberDetailsPage {

	// varible
	// constructor
	// method

	@FindBy(xpath = "//select[@id=\"Age-You\"]")
	private WebElement ageDropDown;

	@FindBy(xpath = "//div[@class=\"next-btn\"]")
	private WebElement nextButton;

	public CoverFoxMemberDetailsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

	public void handleAgeDropDown(String age) throws EncryptedDocumentException, IOException {

		Utility.handleDropDownUsingByVisibleText(ageDropDown, " " + age + " years ");
	}

	public void clickOnNextButton() {
		nextButton.click();
		System.out.println("Clicking On NextButton");
	}

}
