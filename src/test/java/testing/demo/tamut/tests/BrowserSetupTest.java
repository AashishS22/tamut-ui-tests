package testing.demo.tamut.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrowserSetupTest {

    @Test
    public void chromeCanOpenPage() {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get(
                "data:text/html,<html><head><title>Browser Setup</title>"
                + "</head><body><h1>Selenium is working!</h1></body></html>"
            );

            Assert.assertEquals(driver.getTitle(), "Browser Setup");
            System.out.println("Chrome and TestNG are working.");
        } finally {
            driver.quit();
        }
    }
}