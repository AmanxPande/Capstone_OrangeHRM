package hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import utilities.ConfigReader;
import utilities.DriverFactory;

public class Hooks {

	@Before
	public  void setup() throws Exception {

		String browser =

				ConfigReader.loadProperty().getProperty("browser");

		DriverFactory.initializeBrowser(browser);

		DriverFactory.getDriver().get(

				ConfigReader.loadProperty().getProperty("url")
		);

		Thread.sleep(2000);
	}

	@After
	public  void close() throws Exception {

		Thread.sleep(3000);

		DriverFactory.getDriver().quit();

	}

}
