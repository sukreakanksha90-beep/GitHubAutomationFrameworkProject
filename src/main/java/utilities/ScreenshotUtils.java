
package utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class ScreenshotUtils {

    public static String captureScreenshot(
            WebDriver driver, String testName) {

        String folderPath = "screenshots";

        try {
            Path folder = Paths.get(folderPath);

            Files.createDirectories(folder);

            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            String filePath = folderPath + "/" + testName + ".png";

           // Files.copy(source.toPath(), Paths.get(filePath));

            Files.copy(
                    source.toPath(),
                    Paths.get(filePath),
                    StandardCopyOption.REPLACE_EXISTING
            );

            return filePath;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
