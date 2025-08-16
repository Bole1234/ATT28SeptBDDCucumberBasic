package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Myhooks
{

	@Before
	public void beforehooks1()
	{
		System.out.println("Before hooks1 is executing");
		
	}
	
	
	@Before
	public void beforehooks2()
	{
		
		System.out.println("After hooks2 is executing");
		
	}
	
	@After
	public void afterhooks1()
	{
		System.out.println("Before hooks1 is executing");
		
	}
	
	
	@After
	public void afterhooks2()
	{
		
		System.out.println("After hooks2 is executing");
		
	}
	
}
