package testing.demo.tamut.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import testing.demo.tamut.pages.HomePage;
import testing.demo.tamut.pages.AlumniPage;
import testing.demo.tamut.pages.WomenPage;

public class AlumniNavigationTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void alumniToWomenPage() {
        SoftAssert checks = new SoftAssert();

        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.openAlumniAndFriends();

        AlumniPage alumni = new AlumniPage(driver);

        checks.assertTrue(
                alumni.isOrderAlumniBrickDisplayed(),
                "Order Alumni Brick link should be visible");

        checks.assertTrue(
                alumni.isJoinAlumniAssociationDisplayed(),
                "Join the Alumni Association link should be visible");

        checks.assertTrue(
                alumni.isUpdateAlumniInformationDisplayed(),
                "Update Alumni Information link should be visible");

        checks.assertTrue(
                alumni.isWomenLinkDisplayed(),
                "Women for A&M-Texarkana link should be visible");

        alumni.openWomenPage();

        WomenPage womenPage = new WomenPage(driver);

        checks.assertTrue(
                womenPage.hasExpectedTitle(),
                "Page title should contain Women for A&M Texarkana");

        checks.assertTrue(
                womenPage.isScholarshipDonationDisplayed(),
                "Make a Scholarship Donation link should be visible");

        checks.assertTrue(
                womenPage.isJoinWomenDisplayed(),
                "Join Women for A&M link should be visible");

        checks.assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}