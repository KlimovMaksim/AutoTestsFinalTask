package ru.klimov.mobile;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import ru.klimov.utils.AppiumDriverManager;


public class WikipediaMobileTests {

    @BeforeClass
    public void setUp() {
        AppiumDriverManager.getDriver();
    }

    @Test(priority = 1, description = "Проверка отображения главной страницы и основных элементов")
    public void testMainScreenDisplayed() {
        MobilePage mobilePage = new MobilePage();
        Assert.assertTrue(mobilePage.isMainScreenDisplayed(), "Главный экран должен отображаться");
        Assert.assertTrue(mobilePage.isSearchContainerDisplayed(), "Контейнер поиска должен отображаться на главном экране");
    }

    @Test(priority = 2, description = "Проверка поиска и навигации")
    public void testSearchArticleAndOpen() {
        MobilePage mobilePage = new MobilePage();
        String searchQuery = "Java";
        mobilePage.search(searchQuery);
        Assert.assertTrue(mobilePage.hasSearchResults(), "Результаты поиска не были найдены: " + searchQuery);
        String firstResultTitle = mobilePage.getFirstResultTitle();
        Assert.assertNotNull(firstResultTitle, "Заголовок в результатах поиска равен null");
        mobilePage.clickFirstResult();
        Assert.assertTrue(mobilePage.isArticleContentDisplayed(), "В статье не отображается контент");
        String articleTitle = mobilePage.getArticleTitle();
        Assert.assertNotNull(articleTitle, "Заголовок статьи равен null");
    }

    @Test(priority = 3, description = "Проверка наличия и корректности заголовка открытой статьи")
    public void testArticleTitleDisplay() {
        MobilePage mobilePage = new MobilePage();
        String searchQuery = "Java";
        mobilePage.search(searchQuery).clickFirstResult();
        Assert.assertTrue(mobilePage.isArticleTitleDisplayed(), "Заголовок статьи не отобразился");
        String articleTitle = mobilePage.getArticleTitle();
        Assert.assertNotNull(articleTitle, "Заголовок статьи отсутствует (null)");
        Assert.assertFalse(articleTitle.isEmpty(), "Заголовок статьи пуст");
        Assert.assertTrue(articleTitle.length() > 0, "Текст в заголовке статьи отсутствует");
    }

    @Test(priority = 4, description = "Проверка скроллинга статьи и видимости элементов")
    public void testScrollArticleAndCheckElement() {
        MobilePage mobilePage = new MobilePage();
        String searchQuery = "Selenium";
        mobilePage.search(searchQuery).clickFirstResult();
        Assert.assertTrue(mobilePage.isArticleContentDisplayed(), "Содержимое статьи не отображается");
        mobilePage.scrollDown();
        Assert.assertTrue(mobilePage.isArticleContentDisplayed(), "После прокрутки контент статьи исчез");
        mobilePage.scrollToText("software");
    }

    @DataProvider(name = "searchQueries")
    public Object[][] getSearchQueries() {
        return new Object[][]{
                {"TestNG"},
                {"Automation"},
                {"Android"}
        };
    }

    @Test(priority = 5, dataProvider = "searchQueries", description = "Тестирование поиска с различными входными данными")
    public void testMultipleSearchQueries(String searchQuery) {
        MobilePage mobilePage = new MobilePage();
        mobilePage.search(searchQuery);
        Assert.assertTrue(mobilePage.hasSearchResults() || mobilePage.isNoResultsMessageDisplayed(),
                "По запросу '" + searchQuery + "' не найдены ни результаты, ни сообщение об их отсутствии");
        if (mobilePage.hasSearchResults()) {
            String firstResultTitle = mobilePage.getFirstResultTitle();
            Assert.assertNotNull(firstResultTitle, "Заголовок первого элемента в результатах равен null");
        }
    }

    @Test(priority = 6, description = "Сквозная проверка процесса поиска и перехода к статье")
    public void testSearchAndNavigationFlow() {
        MobilePage mobilePage = new MobilePage();
        String searchQuery = "Appium";
        Assert.assertTrue(mobilePage.isMainScreenDisplayed(), "Главный экран не был загружен");
        mobilePage.search(searchQuery);
        Assert.assertTrue(mobilePage.hasSearchResults(), "Результаты поиска не отображены");
        mobilePage.clickFirstResult();
        Assert.assertTrue(mobilePage.isArticleContentDisplayed(), "Контент открытой статьи не отображается");
        String articleTitle = mobilePage.getArticleTitle();
        Assert.assertNotNull(articleTitle, "Заголовок открытой статьи не найден");
        mobilePage.goBack();
    }

    @AfterClass
    public void tearDown() {
        AppiumDriverManager.quitDriver();
    }
}

