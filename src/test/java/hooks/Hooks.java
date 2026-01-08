package hooks;

import io.cucumber.java.After;

public class Hooks {
	
	 @After
	    public void tearDown() {
	        System.out.println("Test Execution Completed");
	    }

}
