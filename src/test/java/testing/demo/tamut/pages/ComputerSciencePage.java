package testing.demo.tamut.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ComputerSciencePage extends BasePage {

    public ComputerSciencePage(WebDriver driver) {
        super(driver);
        wait.until(
                ExpectedConditions.titleContains("Computer Science"));
    }

    private WebElement visibleLink(String text) {
        return wait.until(browser ->
                browser.findElements(By.linkText(text))
                        .stream()
                        .filter(WebElement::isDisplayed)
                        .findFirst()
                        .orElse(null));
    }

    public boolean isAccreditationDisplayed() {
        return visibleLink("Accreditation").isDisplayed();
    }

    public boolean isFacultyDisplayed() {
        return visibleLink("Faculty").isDisplayed();
    }

    public boolean isApplyLinkDisplayed() {
        return visibleLink(
                "Apply to A&M Texarkana Today").isDisplayed();
    }

    public boolean isVisitUsDisplayed() {
        return visibleLink("Visit Us").isDisplayed();
    }

    public void openVisitUs() {
        visibleLink("Visit Us").click();
    }
}