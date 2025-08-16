package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps
{

	
	 @When("I enter the credentials")
	 public void enterCredentials() 
	 {
	  System.out.println("Credentials has been entered");
	  }
	  
	  @Given("I am at the login page") 
	  public void goToLoginPage() 
	  {
	  System.out.println("Navigate to login page");
	  }
	    
	  @Then("I should be able to login")
	  public void validateLogin()
	  {
	  System.out.println("Login validated"); 
	  }
	  
	  @When("I click on login button")
	  public void clickOnLogin() 
	  {
	  System.out.println("clicked on login button");
	  }
	 
	  
	  //@Given("I am at the landing page") 
	  // public void navToLandingPage() 
	  //{ 
	  //System.out.println("navigate to landing page");
		//  }
	  
	  @Then("title should get validated") 
	  public void validateTitle() 
	  {
	  System.out.println("Title validated");
	  }
	  
	 
	
}