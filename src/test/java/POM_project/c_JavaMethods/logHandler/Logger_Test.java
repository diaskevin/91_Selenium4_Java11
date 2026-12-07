package POM_project.c_JavaMethods.logHandler;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.manager.SeleniumManager;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.logging.FileHandler;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Logger_Test {
    Logger logger = Logger.getLogger("My_Test_log");
    @Disabled
    @Test
    public void googlesearch_test() throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://google.com");
        Thread.sleep(4000);
        driver.quit();

    }
    @Disabled
    @Test
    public void logging_test() throws IOException {
        logger.setLevel(Level.FINE);
    //A logger needs a handler. Below 2 are created for this project and both are set to 'level fine'
        Handler handler = new FileHandler("selenium11.xml");
        logger.addHandler(handler);

        Handler handler2 = new FileHandler("selenium22.xml");
        logger.addHandler(handler2);

        Arrays.stream(logger.getHandlers()).forEach(handler1 -> {
            handler1.setLevel(Level.FINE);
        });
//Can ignore this, but it illustrates how to set level for 'classes'
        Logger.getLogger(RemoteWebDriver.class.getName()).setLevel(Level.FINEST);
        Logger.getLogger(SeleniumManager.class.getName()).setLevel(Level.SEVERE);

//Write to logger
        logger.warning("this is a warning");
        logger.info("this is useful information");
        logger.fine("this is detailed debug information");

//Reading the Array and creating a String  of 'content' that can be asserted
        byte[] bytes = Files.readAllBytes(Paths.get("selenium11.xml"));
        String fileContent = new String(bytes);

        Assertions.assertTrue(fileContent.contains("this is a warning"));
        Assertions.assertTrue(fileContent.contains("this is useful information"));
        Assertions.assertTrue(fileContent.contains("this is detailed debug information"));
    }
}