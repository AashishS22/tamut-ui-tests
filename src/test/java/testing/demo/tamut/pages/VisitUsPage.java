package testing.demo.tamut.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class VisitUsPage extends BasePage {

    public VisitUsPage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.titleContains("Visit Us"));
    }

    public boolean isUpcomingEventsDisplayed() {
        return waitUntilVisible(
                By.linkText("Upcoming Events")).isDisplayed();
    }

    public boolean isCampusTourDisplayed() {
        return waitUntilVisible(
                By.linkText("Schedule a Campus Tour")).isDisplayed();
    }

    public boolean isVirtualTourDisplayed() {
        return waitUntilVisible(
                By.linkText("Virtual Tour")).isDisplayed();
    }
}