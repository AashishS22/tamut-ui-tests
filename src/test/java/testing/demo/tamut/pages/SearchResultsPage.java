package testing.demo.tamut.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultsPage extends BasePage {

    private final By computerScienceResults = By.xpath(
            "//a[contains(@class,'gs-title')]"
            + "[contains(normalize-space(.),'Computer Science')]"
    );

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isComputerScienceResultDisplayed() {
        return waitUntilVisible(computerScienceResults).isDisplayed();
    }

    public void openFirstComputerScienceResult() {
        clickWhenReady(computerScienceResults);
    }
    private By womenResults() {
        return By.xpath(
                "//a[contains(@class,'gs-title')]"
                + "[contains(normalize-space(.),'Women')]"
        );
    }

    public boolean isWomenResultDisplayed() {
        return waitUntilVisible(womenResults()).isDisplayed();
    }

    public void openFirstWomenResult() {
        clickWhenReady(womenResults());
    }
}