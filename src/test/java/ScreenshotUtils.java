import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

    public static void takeScreenshot(WebDriver driver) {
        try {
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String fileName = "screenshot_" + timestamp + ".png";
            File destinationFile = new File("screenshots/" + fileName);
            destinationFile.getParentFile().mkdirs();
            FileUtils.copyFile(screenshot, destinationFile);
            System.out.println("Скриншот сохранен: " + destinationFile.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении скриншота: " + e.getMessage());
            e.printStackTrace();
        }
    }
}