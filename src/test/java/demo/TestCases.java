package demo;

import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import demo.utils.ExcelDataProvider;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider { // Lets us read the data

    ChromeDriver driver;

    /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
     */

 /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }

    @Test
    public void testCase01() {
        System.out.println("Test Case 01: Navigate to YouTube and verify the title");
        Wrappers.navigateToUrl(driver, "https://www.youtube.com/");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(driver.getTitle(), "YouTube");
        softAssert.assertAll();
        Wrappers.clickElement(driver, By.xpath("//a[text()='About']"));
        String aboutPageText = Wrappers.getAboutPageText(driver, By.xpath("//div[contains(@class,'glue-content')]"));
        System.out.println("About Page Text: " + aboutPageText);
        System.out.println("Test Case 01: Completed");
    }

    @Test
    public void testCase02() {
        System.out.println("Test Case 02: Navigate to YouTube Movies & TV and check if the last movie is matured");
        Wrappers.navigateToUrl(driver, "https://www.youtube.com/");
        Wrappers.clickElement(driver, By.xpath("//yt-formatted-string[text()='Movies & TV']"));
        Wrappers.scrollToExtremeRight(driver, By.xpath("(//button[@aria-label='Next'])[2]"));
        Boolean isMatured = Wrappers.isLastMovieMatured(driver);
        System.out.println("Is the last movie matured? " + isMatured);
        Boolean isCategoryPresent = Wrappers.movieCategory(driver);
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(isCategoryPresent, "Movie category is not present");
        softAssert.assertAll();
        System.out.println("Is the movie category present? " + isCategoryPresent);
        System.out.println("Test Case 02: Completed");
    }

    @Test
    public void testCase03() {
        System.out.println("Test Case 03: Navigate to Music and verify the rightmost playlist has <= 50 tracks");
        Wrappers.navigateToUrl(driver, "https://www.youtube.com/");
        Wrappers.clickElement(driver, By.xpath("//yt-formatted-string[text()='Music']"));
        Wrappers.waitForElementToBeVisible(driver, By.xpath("(//ytd-rich-item-renderer[last()])[1]//h3//a//span[contains(@class,'ytAttributedStringHost')]"), 10);
        String text = driver.findElement(By.xpath("(//ytd-rich-item-renderer[last()])[1]//h3//a//span[contains(@class,'ytAttributedStringHost')]")).getText();
        System.out.println("Name of the last playlist: " + text);
        Boolean status = Wrappers.playlistTrackLessOrEqual(driver, By.xpath("(//ytd-rich-item-renderer[last()])[1]//a//div[@class='ytBadgeShapeText']"), 50);
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(status, "Tracks listed is greater than 50");
        softAssert.assertAll();
        System.out.println("Test Case 03: Completed");
    }

    @Test
    public void testCase04() {
        Wrappers.navigateToUrl(driver, "https://www.youtube.com/");
        Wrappers.clickElement(driver, By.xpath("//yt-formatted-string[text()='Show more']"));
        Wrappers.clickElement(driver, By.xpath("//yt-formatted-string[text()='News']"));
        Wrappers.waitForElementToBeVisible(driver, By.xpath("//ytd-post-renderer[contains(@class,'style-scope')]"), 10);
        Wrappers.getTitleAndBodyNews(driver, By.xpath("//ytd-post-renderer[contains(@class,'style-scope')]"));
    }

    @Test(dataProvider = "excelData")
    public void testCase05(String searchItem) {
        Wrappers.navigateToUrl(driver, "https://www.youtube.com/");
        System.out.println("Searching for: " + searchItem);
        Wrappers.searchText(driver, By.xpath("//input[@name='search_query']"), searchItem);

        long totalViews = 0;

        while (totalViews < 100000000) {

            totalViews = Wrappers.getTotalViews(driver,By.xpath("//ytd-video-renderer"),By.xpath(".//div[@id='metadata-line']/span[contains(@class,'inline-metadata-item')][1]"));

            if (totalViews < 100000000) {
                Wrappers.scrollDown(driver);
            }
        }

        System.out.println(
                "Search: " + searchItem
                + " | Total Views: " + totalViews
        );

    }

}
