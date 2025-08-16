package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features = {"src\\test\\java\\steps\\ProfileSteps.java"},
		
		glue = {"steps"},
		
		plugin = {"pretty"}
		
		)

public class ProfileRunner extends AbstractTestNGCucumberTests{

	
}
