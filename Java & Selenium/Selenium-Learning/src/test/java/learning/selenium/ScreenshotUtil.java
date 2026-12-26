
package learning.selenium;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {

    public static String captureScreenshot(
            WebDriver driver, String testName) throws IOException {

        String timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
        );

        Path screenshotDirectory =
                Paths.get("test-output", "screenshots");

        Files.createDirectories(screenshotDirectory);

        Path screenshotPath = screenshotDirectory.resolve(
                testName + "_" + timestamp + ".png"
        );

        File sourceFile = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        Files.copy(
                sourceFile.toPath(),
                screenshotPath,
                StandardCopyOption.REPLACE_EXISTING
        );

        return screenshotPath.toString();
    }
}
