package ru.klimov.web;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ru.klimov.utils.Config;
import ru.klimov.utils.WebDriverManger;

public class WikipediaWebTests {

    private WebDriver driver;
    private WikipediaPage wikipediaPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = WebDriverManger.createDriver();
        driver.manage().window().maximize();
        driver.get(Config.BASE_URL);
        wikipediaPage = new WikipediaPage(driver);
    }

    @Test(priority = 1, description = "Проверка отображения главной страницы и основных элементов")
    public void testMainPageLoadAndElementsDisplay() {
        Assert.assertTrue(wikipediaPage.isMainPageContentDisplayed(), "Главная страница не отображаетася");
    }

    @Test(priority = 2, description = "Проверка наличия на главное странице блока 'Знаете ли вы?'")
    public void testRecommendSectionDisplay() {
        wikipediaPage.isMainPageContentDisplayed();
        Assert.assertTrue(wikipediaPage.isRecommendSectionDisplayed(), "На главное странице блока 'Знаете ли вы?' не отобразился");
    }

    @Test(priority = 3,description = "Проверка навигации и содержания полученной страницы")
    public void testNavigationFlow() {
        String searchQuery = "Selenium WebDriver";
        WikipediaPage searchResultsPage = wikipediaPage.search(searchQuery);
        Assert.assertTrue(searchResultsPage.hasSearchResults(), "Результаты поиска не были найдены");
        WikipediaPage articlePage = searchResultsPage.clickFirstResult();
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), "На странице должны быть элементы");

    }

    @Test(priority = 4, description = "Проверка отображения результатов поиска")
    public void testSearchFunctionality() {
        String searchQuery = "Java";
        String expectedArticleTitle = "Java";
        wikipediaPage.searchFor(searchQuery);
        String heading = wikipediaPage.getFirstHeadingText();
        Assert.assertEquals(heading, expectedArticleTitle, "Поиск провалился. Ожидалось: '" + expectedArticleTitle + "', но получено: " + heading);
    }

    @Test(priority = 5, description = "Проверка перехода на случайную страницу")
    public void testRandomPageNavigation() {
        wikipediaPage.isMainPageContentDisplayed();
        String originalUrl = driver.getCurrentUrl();
        wikipediaPage.clickRandomPageLink();
        Assert.assertNotEquals(driver.getCurrentUrl(), originalUrl, "Переход на другую страницу не получился");
    }

    @Test(priority = 6, description = "Проверка ввода в поисковой запрос")
    public void testSearchInputInteractivity() {
        wikipediaPage.isMainPageContentDisplayed();
        Assert.assertTrue(wikipediaPage.isSearchInputDisplayedAndEnabled(), "Проверка ввода в поисковой запрос провалилась");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
