package ru.klimov.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.klimov.utils.Config;

import java.time.Duration;
import java.util.List;

public class WikipediaPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By WIKI_LOGO = By.id("p-logo");
    private final By SEARCH_INPUT = By.id("searchInput");
    private final By ARTICLE_HEADING = By.id("firstHeading");
    private final By RANDOM_PAGE_LINK = By.id("n-randompage");
    private final By BODY_CONTENT = By.id("bodyContent");
    private final By RECOMMEND_SECTION = By.id("main-dyk");
    private final By SEARCH_BUTTON = By.id("searchButton");
    private final By SEARCH_RESULT = By.cssSelector(".mw-search-results-container");
    private final By SEARCH_RESULT_COUNT = By.cssSelector(".mw-search-results li");
    private final By FIRST_RESULT_LINK = By.cssSelector(".mw-search-results li:first-child a");

    public WikipediaPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isMainPageContentDisplayed() {
        driver.get(Config.BASE_URL);
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(WIKI_LOGO));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(BODY_CONTENT)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isRecommendSectionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(RECOMMEND_SECTION)).isDisplayed();
    }

    public void searchFor(String query) {
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        searchInput.clear();
        searchInput.sendKeys(query);
        searchInput.submit();
    }

    public String getFirstHeadingText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ARTICLE_HEADING)).getText().trim();
    }

    public void clickRandomPageLink() {
        WebElement randomLink = wait.until(ExpectedConditions.elementToBeClickable(RANDOM_PAGE_LINK));
        randomLink.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(BODY_CONTENT));
    }

    public boolean isSearchInputDisplayedAndEnabled() {
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        return searchInput.isDisplayed() && searchInput.isEnabled();
    }

    public WikipediaPage search(String searchQuery) {
        sendKeys(SEARCH_INPUT, searchQuery);
        return clickSearchButton();
    }

    private WikipediaPage clickSearchButton() {
        WebElement until = wait.until(ExpectedConditions.elementToBeClickable(SEARCH_BUTTON));
        until.click();
        return new WikipediaPage(driver);
    }

    protected void sendKeys(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    public boolean hasSearchResults() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_RESULT));
            List<WebElement> results = driver.findElements(SEARCH_RESULT_COUNT);
            return !results.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public WikipediaPage clickFirstResult() {
        WebElement until = wait.until(ExpectedConditions.elementToBeClickable(FIRST_RESULT_LINK));
        until.click();
        return new WikipediaPage(driver);
    }

    public boolean isArticleContentDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(BODY_CONTENT));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
