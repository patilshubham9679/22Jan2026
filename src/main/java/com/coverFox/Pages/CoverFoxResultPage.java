package com.coverFox.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFoxResultPage {

	@FindBy(xpath = "//div[contains(text(),'matching Health Insurance Plans')]")
	private WebElement matchingResults;

	public CoverFoxResultPage(WebDriver driver) {

		PageFactory.initElements(driver, this);

	}

	public String getmatchingResultNumber() {
		String result = matchingResults.getText();
		System.out.println("Fetching Matching Result");
		String[] temp = result.split(" ");
		String FinalResult = temp[0];
		return FinalResult;
	}
}
