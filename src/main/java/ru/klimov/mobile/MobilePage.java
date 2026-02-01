package ru.klimov.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.klimov.utils.AppiumDriverManager;
import ru.klimov.utils.Config;

import java.time.Duration;
import java.util.List;

public class MobilePage {
    protected AppiumDriver driver;
    protected WebDriverWait wait;
    
    private By searchContainer = AppiumBy.id("org.wikipedia:id/search_container");
    private By searchInputMain = AppiumBy.id("org.wikipedia:id/search_src_text"); // Конфликт имен с SearchResultsPage
    private By searchCloseButton = AppiumBy.id("org.wikipedia:id/search_close_btn");
    private By mainToolbar = AppiumBy.id("org.wikipedia:id/main_toolbar");
    private By feedView = AppiumBy.id("org.wikipedia:id/feed_content");
    private By exploreTab = AppiumBy.xpath("//android.widget.FrameLayout[@content-desc='Explore']");
    private By searchTab = AppiumBy.xpath("//android.widget.FrameLayout[@content-desc='Search']");

    private By searchResultsList = AppiumBy.id("org.wikipedia:id/search_results_list");
    private By searchResultItem = AppiumBy.id("org.wikipedia:id/page_list_item_container");
    private By searchResultTitle = AppiumBy.id("org.wikipedia:id/page_list_item_title");
    private By noResultsMessage = AppiumBy.id("org.wikipedia:id/search_empty_message");
    private By searchInputResult = AppiumBy.id("org.wikipedia:id/search_src_text");

    private By articleTitle = AppiumBy.id("org.wikipedia:id/view_page_title_text");
    private By articleContent = AppiumBy.id("org.wikipedia:id/view_page_content_text");
    private By articleWebView = AppiumBy.id("org.wikipedia:id/page_web_view");
    private By backButton = AppiumBy.xpath("//android.widget.ImageButton[@content-desc='Navigate up']");
    private By addToReadingListButton = AppiumBy.id("org.wikipedia:id/page_action_bar_bookmark");
    private By articleHeader = AppiumBy.id("org.wikipedia:id/view_page_header");

    public MobilePage() {
        this.driver = AppiumDriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Config.APPIUM_TIMEOUT));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    protected WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void clickElement(By locator) {
        waitForElementClickable(locator).click();
    }

    protected void sendKeys(By locator, String text) {
        WebElement element = waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitForElementVisible(locator).getText();
    }

    protected boolean isElementPresent(By locator) {
        try {
            waitForElementVisible(locator);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    protected void scrollToElement(By locator) {
        try {
            waitForElementVisible(locator);
        } catch (Exception e) {
            // Элемент не найден
        }
    }

    public void clickSearchContainer() {
        clickElement(searchContainer);
    }

    public void enterSearchQuery(String query) {
        waitForElementVisible(searchInputMain);
        sendKeys(searchInputMain, query);
    }

    public MobilePage search(String query) {
        clickSearchContainer();
        enterSearchQuery(query);
        return this;
    }

    public boolean isMainScreenDisplayed() {
        return isElementPresent(mainToolbar) || isElementPresent(feedView);
    }

    public boolean isSearchContainerDisplayed() {
        return isElementPresent(searchContainer);
    }

    public void clickExploreTab() {
        clickElement(exploreTab);
    }

    public void clickSearchTab() {
        clickElement(searchTab);
    }

    public void closeSearch() {
        if (isElementPresent(searchCloseButton)) {
            clickElement(searchCloseButton);
        }
    }

    public int getSearchResultsCount() {
        try {
            waitForElementVisible(searchResultsList);
            List<WebElement> results = driver.findElements(searchResultItem);
            return results.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public MobilePage clickFirstResult() {
        waitForElementVisible(searchResultsList);
        List<WebElement> results = driver.findElements(searchResultItem);
        if (!results.isEmpty()) {
            results.get(0).click();
        }
        return this;
    }

    public String getFirstResultTitle() {
        try {
            waitForElementVisible(searchResultsList);
            List<WebElement> titles = driver.findElements(searchResultTitle);
            if (!titles.isEmpty()) {
                return titles.get(0).getText();
            }
        } catch (Exception e) {
        }
        return "";
    }

    public boolean hasSearchResults() {
        return getSearchResultsCount() > 0;
    }

    public boolean isNoResultsMessageDisplayed() {
        return isElementPresent(noResultsMessage);
    }

    public String getSearchInputValue() {
        try {
            return waitForElementVisible(searchInputResult).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public List<WebElement> getAllResults() {
        waitForElementVisible(searchResultsList);
        return driver.findElements(searchResultItem);
    }

    public String getArticleTitle() {
        try {
            if (isElementPresent(articleTitle)) {
                return getText(articleTitle);
            } else if (isElementPresent(articleHeader)) {
                return getText(articleHeader);
            }
        } catch (Exception e) {
        }
        return "";
    }

    public boolean isArticleContentDisplayed() {
        return isElementPresent(articleContent) || isElementPresent(articleWebView);
    }

    public boolean isArticleTitleDisplayed() {
        return isElementPresent(articleTitle) || isElementPresent(articleHeader);
    }

    public void goBack() {
        if (isElementPresent(backButton)) {
            clickElement(backButton);
        } else {
            driver.navigate().back();
        }
    }

    public void scrollDown() {
        try {
            if (isElementPresent(articleContent)) {
                scrollToElement(articleContent);
            }
        } catch (Exception e) {
        }
    }

    public boolean scrollToText(String text) {
        try {
            By textLocator = AppiumBy.xpath("//*[contains(@text, '" + text + "')]");
            scrollToElement(textLocator);
            return isElementPresent(textLocator);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAddToReadingListButtonDisplayed() {
        return isElementPresent(addToReadingListButton);
    }
}
