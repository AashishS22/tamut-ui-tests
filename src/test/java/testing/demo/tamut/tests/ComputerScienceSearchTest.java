package testing.demo.tamut.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import testing.demo.tamut.pages.HomePage;
import testing.demo.tamut.pages.SearchResultsPage;
import testing.demo.tamut.pages.ComputerSciencePage;
import testing.demo.tamut.pages.VisitUsPage;

public class ComputerScienceSearchTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void searchComputerScienceAndVisitUs() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.searchFor("Computer Science");

        SearchResultsPage results = new SearchResultsPage(driver);

        Assert.assertTrue(
                results.isComputerScienceResultDisplayed(),
                "Search should display a Computer Science result");

        results.openFirstComputerScienceResult();

        ComputerSciencePage computerScience =
                new ComputerSciencePage(driver);

        Assert.assertTrue(
                computerScience.isAccreditationDisplayed(),
                "Accreditation link should be visible");

        Assert.assertTrue(
                computerScience.isFacultyDisplayed(),
                "Faculty link should be visible");

        Assert.assertTrue(
                computerScience.isApplyLinkDisplayed(),
                "Application link should be visible");

        Assert.assertTrue(
                computerScience.isVisitUsDisplayed(),
                "Visit Us link should be visible");

        computerScience.openVisitUs();

        VisitUsPage visitUs = new VisitUsPage(driver);

        Assert.assertTrue(
                visitUs.getTitle().contains("Visit Us"),
                "Page title should contain Visit Us");

        Assert.assertTrue(
                visitUs.isUpcomingEventsDisplayed(),
                "Upcoming Events link should be visible");

        Assert.assertTrue(
                visitUs.isCampusTourDisplayed(),
                "Schedule a Campus Tour link should be visible");

        Assert.assertTrue(
                visitUs.isVirtualTourDisplayed(),
                "Virtual Tour link should be visible");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}