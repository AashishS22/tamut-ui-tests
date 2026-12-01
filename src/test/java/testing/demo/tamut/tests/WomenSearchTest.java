package testing.demo.tamut.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import testing.demo.tamut.pages.HomePage;
import testing.demo.tamut.pages.SearchResultsPage;
import testing.demo.tamut.pages.WomenPage;

public class WomenSearchTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void searchWomenAndVerifyPage() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.searchFor("Women");

        SearchResultsPage results = new SearchResultsPage(driver);

        Assert.assertTrue(
                results.isWomenResultDisplayed(),
                "Search should display a result containing Women");

        results.openFirstWomenResult();

        WomenPage womenPage = new WomenPage(driver);

        Assert.assertTrue(
                womenPage.hasExpectedTitle(),
                "Page title should contain Women for A&M Texarkana");

        Assert.assertTrue(
                womenPage.isScholarshipDonationDisplayed(),
                "Make a Scholarship Donation link should be visible");

        Assert.assertTrue(
                womenPage.isJoinWomenDisplayed(),
                "Join Women for A&M link should be visible");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}