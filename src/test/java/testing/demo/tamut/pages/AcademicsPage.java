package testing.demo.tamut.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AcademicsPage extends BasePage {

    private final By computerScienceLearnMore = By.xpath(
            "//a[contains(@href,'computer-science/index.html')]"
            + "[contains(normalize-space(.),'Learn More')]"
    );

    public AcademicsPage(WebDriver driver) {
        super(driver);
        wait.until(
                ExpectedConditions.titleContains("Academic Programs"));
    }

    public boolean isUndergraduateProgramsDisplayed() {
        return waitUntilVisible(
                By.linkText("Undergraduate Programs")).isDisplayed();
    }

    public boolean isGraduateProgramsDisplayed() {
        return waitUntilVisible(
                By.linkText("Graduate Programs")).isDisplayed();
    }

    public boolean isDoctorateProgramDisplayed() {
        return waitUntilVisible(
                By.linkText("Doctorate Program")).isDisplayed();
    }

    public boolean isOnlineProgramsDisplayed() {
        return waitUntilVisible(
                By.linkText("Online Programs")).isDisplayed();
    }

    public void openComputerScience() {
        var learnMore = waitUntilVisible(computerScienceLearnMore);

        new Actions(driver)
                .scrollToElement(learnMore)
                .perform();

        clickWhenReady(computerScienceLearnMore);
    }
}