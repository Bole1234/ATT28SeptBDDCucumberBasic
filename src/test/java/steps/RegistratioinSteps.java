package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.List;
import java.util.Map;
import io.cucumber.datatable.DataTable;
public class RegistratioinSteps

{

	@Given("user is at account page")
	public void user_is_at_account_page() {
	    
		System.out.println("Given for account opening");
		
	}

	@When("user enters the following data")
	public void user_enters_the_following_data(DataTable dataTable) {

       //System.out.println("dataTable");
		
	// read the data as list & Map
		
		List<List<String>> data = dataTable.asLists(); 
		
		List<String> data1 = data.get(0);
		
		System.out.println(data1);
		
		for(String element: data1)
		{
			System.out.println(element);
		}
		
		String lastname = data1.get(1);
		
		System.out.println(lastname);
		
		String email = data.get(0).get(2);
		
		System.out.println(email);
		
		
		System.out.println("*************************************");
		
		
        List<Map<String, String>> mapdata = dataTable.asMaps(); 
		
        Map<String, String> mapData1 = mapdata.get(1);
		
		String emailValue = mapData1.get("email");
		
		System.out.println(emailValue);
		
		String emailofZerothIndex=mapdata.get(0).get("email");
		
		System.out.println(emailofZerothIndex);
		
	}

	@When("user click on submit button")
	public void user_click_on_submit_button() {
	   
		
		System.out.println("Submitting the details");
		
	}

	@Then("application should get submitted")
	public void application_should_get_submitted() {
	    
		System.out.println("Application submitted");
		
	}



	
	
}
