package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features = {"src\\test\\resources\\appfeature\\Orders.feature"},
		
		glue = {"steps","hooks"},
		
		plugin = {"pretty"}
		
		
		)

public class OrdersRunner extends AbstractTestNGCucumberTests 
{


}
