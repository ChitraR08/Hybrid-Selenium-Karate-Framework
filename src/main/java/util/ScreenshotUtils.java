
package util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    public static String captureScreenshot(
            WebDriver driver, String testName) {

        // Create screenshot folder
        Path folderPath = Paths.get("screenshots");

        try {
            Files.createDirectories(folderPath);

            // Create unique screenshot name
            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );

            String fileName = testName + "_" + timestamp + ".png";

            // Capture screenshot
            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            // Save screenshot
            Path destination = folderPath.resolve(fileName);

            Files.copy(source.toPath(), destination);

            System.out.println(
                    "Screenshot saved: " + destination.toAbsolutePath()
            );

            return destination.toAbsolutePath().toString();

        } catch (IOException e) {

            System.out.println(
                    "Screenshot capture failed: " + e.getMessage()
            );

            return null;
        }
    }
}
