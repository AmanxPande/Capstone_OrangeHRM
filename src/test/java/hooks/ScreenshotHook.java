package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;

import utilities.ScreenshotUtil;

public class ScreenshotHook {

	@After
	public void takeScreenshotOnFailure(Scenario scenario) {

		if (scenario.isFailed()) {
			ScreenshotUtil.captureScreenshot(scenario.getName());

		}

	}

}