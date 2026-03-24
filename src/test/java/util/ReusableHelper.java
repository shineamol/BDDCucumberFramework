package util;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import StepDefinition.Hooks;

public class ReusableHelper extends Hooks {

	public static String captureScreenshot(String screenShotName) throws IOException {
	    File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	    String destinationDirectory = System.getProperty("user.dir")+"\\Screenshots";
	    String fileName = screenShotName + ".png";
	    File destination = new File(destinationDirectory, fileName);
	    FileUtils.copyFile(source, destination);
	    return destination.getAbsolutePath();
	
}
}
