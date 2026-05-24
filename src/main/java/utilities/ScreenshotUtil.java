package utilities;


import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class ScreenshotUtil {

	public static void captureScreenshot(String screenshotName) {

		try {

			TakesScreenshot ts = (TakesScreenshot) DriverFactory.getDriver();

			File source = ts.getScreenshotAs(OutputType.FILE);

			File destination = new File("./Screenshots/" + screenshotName + ".png");

			FileUtils.copyFile(source, destination);

			System.out.println("Screenshot Saved");

		}

		catch (IOException e) {
			e.printStackTrace();

		}

	}

}