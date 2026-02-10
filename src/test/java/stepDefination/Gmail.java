package stepDefination;

import java.util.List;
import java.util.Map;

import org.testng.Reporter;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Gmail {
	@Given("I m on login Page")
	public void i_m_on_login_page() {
		Reporter.log("I m on login Page", true);
	    
	}
	@When("I provides datails and click on login button")
	public void i_provides_datails_and_click_on_login_button(io.cucumber.datatable.DataTable dataTable) {
//		List<List<String>> testdata = dataTable.asLists();
//		List<String> user1 = testdata.get(0);
//		Reporter.log(user1.get(0), true);
//		Reporter.log(user1.get(1), true);
//		Reporter.log(user1.get(2), true);
		
		List<Map<String, String>> maptestdata = dataTable.asMaps();
		System.out.println(maptestdata.get(0).get("username"));
		System.out.println(maptestdata.get(0).get("password"));
		System.out.println(maptestdata.get(0).get("msg"));
		
		
	    
	}
	@Then("I should naviagte to inbox")
	public void i_should_naviagte_to_inbox() {
		Reporter.log("I should naviagte to inbox", true);
	   
	}

}
