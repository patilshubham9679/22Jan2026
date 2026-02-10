package stepDefination;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.coverFox.DriverConfig.DriverFactory;
import com.coverFox.Pages.CoverFoxAddressDetailsPage;
import com.coverFox.Pages.CoverFoxHomePage;
import com.coverFox.Pages.CoverFoxMemberDetailsPage;
import com.coverFox.Pages.CoverFoxResultPage;
import com.coverFox.Pages.CoverfoxHelathPlan;
import com.coverFox.utils.Utility;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HelthInsurance {

	CoverFoxHomePage coverFoxHomePage = new CoverFoxHomePage(DriverFactory.getDriver());
	CoverfoxHelathPlan coverHelathPlan = new CoverfoxHelathPlan(DriverFactory.getDriver());
	CoverFoxMemberDetailsPage coverFoxMemberDetailsPage = new CoverFoxMemberDetailsPage(DriverFactory.getDriver());
	CoverFoxAddressDetailsPage coverFoxAddressDetailsPage = new CoverFoxAddressDetailsPage(DriverFactory.getDriver());
	CoverFoxResultPage coverFoxResultPage = new CoverFoxResultPage(DriverFactory.getDriver());
	SoftAssert soft = new  SoftAssert();

	@Given("I am on Home Page")
	public void i_am_on_home_page() {

		System.out.println("User is on Home Page");
		// TODO: Add Selenium code to navigate to home page
	}

	@When("I click On Get Started button")
	public void i_click_on_get_started_button() {
		coverFoxHomePage.ClickOngetStartedButton();
		System.out.println("Clicked Get Started");

	}

	@When("I click on Next button")
	public void i_click_on_next_button() throws InterruptedException {
		Thread.sleep(2000);

		System.out.println("Clicked Next");
		coverHelathPlan.clickOnNextButton();

	}

	@When("I provide age as {string} and click on next button")
	public void i_provide_age_as_and_click_on_next_button(String age)
			throws EncryptedDocumentException, IOException, InterruptedException {
		Thread.sleep(2000);
		System.out.println("Provided age: " + age);
		coverFoxMemberDetailsPage.handleAgeDropDown(age);
		coverFoxMemberDetailsPage.clickOnNextButton();
	}

	@When("I provie pincode as {string} ,MobNumber as {string} and click on continue buttons")
	public void i_provie_pincode_as_mob_number_as_and_click_on_continue_buttons(String pincode, String mobNumber)
			throws EncryptedDocumentException, IOException, InterruptedException {
		Thread.sleep(2000);
		System.out.println("Provided pincode: " + pincode + ", Mobile: " + mobNumber);
		coverFoxAddressDetailsPage.enterPincode(pincode);
		coverFoxAddressDetailsPage.enterMobileNumber(mobNumber);
		coverFoxAddressDetailsPage.clickOnNextButton();
	}

	@Then("matching Helth Insurance Plan should be displayed as {string}")
	public void matching_helth_insurance_plan_should_be_displayed_as(String planCount) throws InterruptedException {
		Thread.sleep(4000);
		System.out.println("Plans displayed: " + planCount);
		String actualResult = coverFoxResultPage.getmatchingResultNumber();
		Reporter.log(actualResult, true);
//		if (planCount.equalsIgnoreCase(actualResult)) {
//			System.out.println("matching result plans,Tc passed");
//		} else {
//			System.out.println("no matching result,TC failed");
//		}
		
		//Assert.assertEquals(planCount, true);

	}

	@When("I click on continue buttons")
	public void i_click_on_continue_buttons() throws InterruptedException {
		Thread.sleep(2000);
		System.out.println("I click on continue buttons On adressDetailsPage");
		coverFoxAddressDetailsPage.clickOnNextButton();

	}

	@Then("Validate Error Message")
	public void validate_error_message() throws InterruptedException {
		Thread.sleep(4000);
		System.out.println("Validate Error Message");
		String actualErrormsgpin = coverFoxAddressDetailsPage.getmoberrormessage();
		Reporter.log(actualErrormsgpin , true);
		String actualErrorMsgmobileNumber = coverFoxAddressDetailsPage.getmoberrormessage();
		Reporter.log(actualErrorMsgmobileNumber, true);
		String expErrorMessageMobNumber = "please enter a valid mobile number";
		String expErrorMessagePin = "please enter a valid pincode";
//		soft.assertEquals(actualErrormsgpin, expErrorMessagePin, "Pin error message not matched");
//		Reporter.log("pin error message validation is complete", true);
//		soft.assertEquals(actualErrorMsgmobileNumber, expErrorMessageMobNumber, "Mobile number error message not matched");
//		Reporter.log("Mobile number error message validation is complete", true);
//		soft.assertAll();

	}
}
