# AutoTestsFinalTask
Учебный проект по дисциплине "Тестирование сервисов и приложений". Проект содержит авто тесты для
веб и мобильной версии сайта Википедии. Авто тесты для веб версии реализованы с помощью Selenium.
Авто тесты для мобильной версии реализованы с помощью Appium.

## Технологический стэк
- Java 11
- Maven
- Selenium
- Appium
- TestNG

## Требования для запуска 
- Установленный браузер Chrome
- Java 11 или более новая версия
- Maven
- Эмулятор Android

## Предварительные настройки для запуска авто тестов
Перед запуском тестов необходимо отредактировать класс Config.java, чтобы его поля соответствовали
запущенному на эмулятору Android. Пример конфигурации:
```java
public class Config {

    public static final String BASE_URL = "https://ru.wikipedia.org/wiki/";

    public static final String APPIUM_SERVER_URL = "http://localhost:4723";

    public static final String APPIUM_PLATFORM_NAME = "Android";

    public static final String APPIUM_PLATFORM_VERSION = "11.0";

    public static final String APPIUM_DEVICE_NAME = "emulator-5554";

    public static final String APPIUM_APP_PACKAGE = "org.wikipedia";

    public static final String APPIUM_APP_ACTIVITY = ".main.MainActivity";

    public static final String APPIUM_AUTOMATION_NAME = "UiAutomator2";

    public static final int APPIUM_TIMEOUT = 30;

}
```

Для сборки проекта необходимо ввести команду.
```
mvn clean install -DskipTests=true
```

### Предварительные настройки для мобильных тестов
Необходимо установить Appium через менеджер пакетов npm.
```
# Установка Appium
npm install -g appium
npm install -g appium-doctor

# Проверка установки
appium --version

# Запуск
appium
```

Также для запуска мобильных тестов необходимо развернуть эмулятор Android устройства. В рамках данного
проекта эмулятор создается через Android Studio. Для эмулятора используется Pixel 4 API 30.
После запуска эмулятора необходимо установить на него приложение Wikipedia, что можно сделать через Google Play.
![img.png](img.png)
Также эмулятор будет виден через `adb devices`
![img_1.png](img_1.png)

## Запуск автотестов
Для запуска веб тестов необходимо перейти в ru.klimov.web.WikipediaWebTests, для мобильных -
в ru.klimov.mobile.WikipediaMobileTests. 
Запустить тесты можно через кнопку для запуска тестов в IntelliJ IDEA. Аналогично тесты запускаются и 
для мобильной версии Википедии. 

![img_2.png](img_2.png)

### Результаты запуска автотестов
![img_3.png](img_3.png)

### Описание мобильных тестов
- testMainScreenDisplayed - Проверка отображения главной страницы и основных элементов
- testSearchArticleAndOpen - Проверка поиска и навигации
- testArticleTitleDisplay - Проверка наличия и корректности заголовка открытой статьи
- testScrollArticleAndCheckElement - Проверка скроллинга статьи и видимости элементов
- testMultipleSearchQueries - Тестирование поиска с различными входными данными
- testSearchAndNavigationFlow - Сквозная проверка процесса поиска и перехода к статье

### Описание веб тестов 
- testMainPageLoadAndElementsDisplay - Проверка отображения главной страницы и основных элементов
- testRecommendSectionDisplay - Проверка наличия на главное странице блока 'Знаете ли вы?'
- testNavigationFlow - Проверка навигации и содержания полученной страницы
- testSearchFunctionality - Проверка отображения результатов поиска
- testRandomPageNavigation - Проверка перехода на случайную страницу
- testSearchInputInteractivity - Проверка ввода в поисковой запрос