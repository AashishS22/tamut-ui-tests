package testing.demo.tamut.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WomenPage extends BasePage {

    public WomenPage(WebDriver driver) {
        super(driver);
        wait.until(
                ExpectedConditions.titleContains("Women for A&M"));
    }

    public boolean isScholarshipDonationDisplayed() {
        return waitUntilVisible(
                By.linkText("Make a Scholarship Donation"))
                .isDisplayed();
    }

    public boolean isJoinWomenDisplayed() {
        return waitUntilVisible(
                By.partialLinkText("Join Women for A&M"))
                .isDisplayed();
    }

    public boolean hasExpectedTitle() {
        String title = getTitle()
                .replace('-', ' ')
                .replace('\u2013', ' ')
                .replace('\u2014', ' ')
                .replaceAll("\\s+", " ");

        return title.contains("Women for A&M Texarkana");
    }
}