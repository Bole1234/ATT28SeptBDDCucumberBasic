package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginWithDataSteps 
{
	
	@Given("user should be at loginpage")
	public void user_should_be_at_loginpage() {
	  
		System.out.println("Navigate to loginpage");
		
	}

	@When("user enters username as {string}")
	public void user_enters_username_as(String uname) {
	    
		 System.out.println("Entering usename as "+uname);
		
	}

	@When("user enters password as {string}")
	public void user_enters_password_as(String pwd) {
	    
		System.out.println("Entering password as "+pwd);
	}

	@When("user click on submit button number {int}")
	public void user_click_on_submit_button_number(Integer int1) {
	   
		System.out.println("Clicked on Login");
		
	}

	@Then("user should get logged into application")
	public void user_should_get_logged_into_application() {
	    
		System.out.println("Login Validated");
		
	}


	
	
}
