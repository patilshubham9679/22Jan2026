package com.coverFox.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFoxHomePage {

	// varible

	@FindBy(xpath = "//button[text()='Get Started']")
	private WebElement getStartedButton;

	// constructor
	public CoverFoxHomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

	// method
	public void ClickOngetStartedButton() {
		getStartedButton.click();

		System.out.println("clicking on Started button on Home page");
	}
}
