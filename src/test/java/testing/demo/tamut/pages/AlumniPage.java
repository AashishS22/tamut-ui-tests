package testing.demo.tamut.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AlumniPage extends BasePage {

    public AlumniPage(WebDriver driver) {
        super(driver);
        wait.until(
                ExpectedConditions.titleContains("Alumni and Friends"));
    }

    private WebElement visibleLink(String text) {
        return wait.until(browser ->
                browser.findElements(By.linkText(text))
                        .stream()
                        .filter(WebElement::isDisplayed)
                        .findFirst()
                        .orElse(null));
    }

    public boolean isOrderAlumniBrickDisplayed() {
        return visibleLink("Order Alumni Brick").isDisplayed();
    }

    public boolean isJoinAlumniAssociationDisplayed() {
        return driver.findElements(
                By.linkText("Join the Alumni Association"))
                .stream()
                .anyMatch(WebElement::isDisplayed);
    }

    public boolean isUpdateAlumniInformationDisplayed() {
        return visibleLink("Update Alumni Information").isDisplayed();
    }

    public boolean isWomenLinkDisplayed() {
        return visibleLink("Women for A&M-Texarkana").isDisplayed();
    }

    public void openWomenPage() {
        visibleLink("Women for A&M-Texarkana").click();
    }
}