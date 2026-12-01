package testing.demo.tamut.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;


public class HomePage extends BasePage {

    private final By aboutMenu =
            By.xpath("//a[@title='About TAMUT']");

    private final By visitUsLink = By.xpath(
            "//li[a[@title='About TAMUT']]"
            + "//ul[contains(@class,'submenu-nav')]"
            + "//a[normalize-space()='Visit Us']"
    );

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://tamut.edu/");
        waitUntilVisible(aboutMenu);
    }

    public void openVisitUsFromAbout() {
        new Actions(driver)
                .moveToElement(waitUntilVisible(aboutMenu))
                .perform();

        clickWhenReady(visitUsLink);
    }
    public void searchFor(String searchText) {
        var searchBox = waitUntilVisible(By.id("searchBox"));
        searchBox.clear();
        searchBox.sendKeys(searchText);
        searchBox.sendKeys(Keys.ENTER);
    }
    public void openAcademics() {
        clickWhenReady(
                By.xpath("//a[@title='Academics Programs']"));
    }
    public void openAlumniAndFriends() {
        clickWhenReady(By.linkText("Alumni & Friends"));
    }
  
}