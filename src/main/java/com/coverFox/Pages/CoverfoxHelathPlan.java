package com.coverFox.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverfoxHelathPlan {
	
	//varible
	//constructor
	//method
	
	
	@FindBy(xpath="//div[@class=\"next-btn\"]")
	private WebElement nextButton;
	
	
	public CoverfoxHelathPlan (WebDriver driver) {
		PageFactory.initElements( driver,this);
	}
	
	public void clickOnNextButton() {
		nextButton.click();
	}

}
