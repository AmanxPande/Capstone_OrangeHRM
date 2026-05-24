package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

		features = "src/test/resources/feature",
		glue = {
				"stepdefinitions",
				"hooks"
		},
		
				//tags = "@Login",
	    //tags="@ForgotPassword",
			//tags ="@AddEditDelete",
		//tags = "@Admin",
		
	//tags="@AddEmployee or @SearchEmployee",
	//	tags="@SearchEmployee",
	//	tags = "@PIM",
	//	tags = "@EditEmployee",
				
//tags = "@DeleteEmployee",
		//tags = "@DeleteUser",
		//		tags = "@ContactDetails",
		//tags = "@Logout",
	tags="@Smoke",  //to run all the scenarios
		
		plugin = {
				"pretty",
				"html:target/cucumber-reports/cucumber.html",
				"json:target/cucumber-reports/cucumber.json",
				"junit:target/cucumber-reports/cucumber.xml",
				"rerun:target/cucumber-reports/failed-scenarios.txt"
		},
		monochrome = true

)

public class TestRunner extends AbstractTestNGCucumberTests {

}
