package hooks;

import base.LibraryClass;
import io.cucumber.java.After;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.AfterAll;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;

public class Hooks extends LibraryClass {
    private static int screenshotCounter = 1;

    @BeforeAll
    public static void setUpAll() {
        cleanScreenshotsFolder();
        initializeBrowser();      
    }

    @AfterAll
    public static void tearDownAll() {
        closeBrowser();
    }

    @After
    public void takeScreenshotAfterScenario() {
        try {
            String currentUrl = driver.getCurrentUrl().toLowerCase();
            String pageName = "page";

            if (currentUrl.contains("hotelbooking")) {
                pageName = "hotelbooking";
            } else if (currentUrl.contains("ticketbookingform")) {
                pageName = "ticketbooking";
            }

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            String fileName = pageName + screenshotCounter++ + ".png";

            String destPath = System.getProperty("user.dir") + "/screenshots/" + fileName;

            FileUtils.copyFile(src, new File(destPath));
            System.out.println("Screenshot saved: " + destPath);
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        }
    }
    

    private static void cleanScreenshotsFolder() {
        try {
            File folder = new File(System.getProperty("user.dir") + "/screenshots");
            if (folder.exists()) {
                for (File file : folder.listFiles()) {
                    if (file.isFile())
                    	file.delete();
                }
                System.out.println("Old screenshots deleted.");
            } else {
                folder.mkdirs();
                System.out.println("Screenshots folder created.");
            }
        } catch (Exception e) {
            System.err.println("Could not clean screenshots folder: " + e.getMessage());
        }
    }
}
