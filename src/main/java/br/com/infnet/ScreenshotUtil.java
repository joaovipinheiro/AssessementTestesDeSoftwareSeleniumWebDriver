package br.com.infnet;

import org.openqa.selenium.*;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ScreenshotUtil {

    public static void captureScreenshot(WebDriver driver, String testName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), Paths.get("screenshots", testName + ".png"));
        } catch (Exception e) {
            System.out.println("Erro ao capturar screenshot: " + e.getMessage());
        }
    }
}