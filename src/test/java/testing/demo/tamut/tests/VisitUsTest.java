package testing.demo.tamut.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import testing.demo.tamut.pages.HomePage;
import testing.demo.tamut.pages.VisitUsPage;

public class VisitUsTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void aboutMenuOpensVisitUs() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.openVisitUsFromAbout();

        VisitUsPage visitUsPage = new VisitUsPage(driver);

        Assert.assertTrue(
                visitUsPage.getTitle().contains("Visit Us"),
                "Page title should contain Visit Us");

        Assert.assertTrue(
                visitUsPage.isUpcomingEventsDisplayed(),
                "Upcoming Events link should be visible");

        Assert.assertTrue(
                visitUsPage.isCampusTourDisplayed(),
                "Schedule a Campus Tour link should be visible");

        Assert.assertTrue(
                visitUsPage.isVirtualTourDisplayed(),
                "Virtual Tour link should be visible");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}