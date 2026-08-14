package demo.wrappers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wrappers {

    /*
     * Write your selenium wrappers here
     */
    public static void navigateToUrl(WebDriver driver, String url) {
        driver.get(url);
    }

    public static void clickElement(WebDriver driver, By locator) {
        Wrappers.waitForElementToBeClickable(driver, locator, 10);
        driver.findElement(locator).click();
    }

    public static String getAboutPageText(WebDriver driver, By locator) {
        Wrappers.waitForElementToBeVisible(driver, locator, 10);
        return driver.findElement(locator).getText();
    }

    public static void waitForElementToBeClickable(WebDriver driver, By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void waitForElementToBeVisible(WebDriver driver, By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static void waitForElementToBeInVisible(WebDriver driver, By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static void scrollToExtremeRight(WebDriver driver, By locator) {
        Wrappers.waitForElementToBeVisible(driver, locator, 10);
        while (!driver.findElements(locator).isEmpty()) {
            WebElement element = driver.findElement(locator);

            if (!element.isDisplayed()) {
                break;
            }
            element.click();
        }
    }

    public static Boolean isLastMovieMatured(WebDriver driver) {
        Boolean isMatured;

        List<WebElement> movieElements = driver.findElements(By.xpath("//div[@id='items']/ytd-grid-movie-renderer"));

        WebElement lastMovieElement = movieElements.get(movieElements.size() - 1);
        WebElement matureBadgeElement = lastMovieElement.findElement(By.xpath(".//div[@class='badge-shape ytBadgeSupportedRendererBadgeShape'][2]//div"));
        String badgeText = matureBadgeElement.getText();
        isMatured = badgeText.equals("A");
        return isMatured;
    }

    public static Boolean movieCategory(WebDriver driver) {
        Boolean isCategoryPresent = false;

        List<WebElement> movieElements = driver.findElements(By.xpath("//div[@id='items']/ytd-grid-movie-renderer"));

        for (WebElement movieElement : movieElements) {
            List<WebElement> categoryElements = movieElement.findElements(By.xpath("./a/span"));
            for (WebElement categoryElement : categoryElements) {
                String categoryText = categoryElement.getText();
                if (categoryText.contains("Comedy") || categoryText.contains("Animation") || categoryText.contains("Drama")) {
                    isCategoryPresent = true;
                    return isCategoryPresent;
                }
            }
        }
        return isCategoryPresent;

    }

    public static Boolean playlistTrackLessOrEqual(WebDriver driver, By locator, int number) {
        Boolean status;
        Wrappers.waitForElementToBeVisible(driver, locator, 10);

        WebElement tracks = driver.findElement(locator);
        int count = Integer.parseInt(tracks.getText().replaceAll("[^0-9]", ""));
        System.out.println("tracks : " + count);

        if (count <= number) {
            status = true;
        } else {
            status = false;
        }
        return status;
    }

    public static void getTitleAndBodyNews(WebDriver driver, By locator) {
        List<WebElement> newsPosts = driver.findElements(locator);

        int totalLikes = 0;

        for (int i = 0; i < 3; i++) {

            WebElement post = newsPosts.get(i);

            String title = post.findElement(By.xpath(".//div[@id='header']//a//span[contains(@class,'ytd-post')]")).getText();

            String body = post.findElement(By.xpath(".//div[@id='body']//yt-formatted-string[@id='home-content-text']")).getText();

            List<WebElement> likes = post.findElements(By.xpath(".//div[@id='toolbar']//span[@id='vote-count-middle']"));

            int likeCount = 0;

            if (!likes.isEmpty()) {
                likeCount = Integer.parseInt(
                        likes.get(0).getText().replaceAll("[^0-9]", ""));
            }

            totalLikes += likeCount;

            System.out.println("Title: " + title);
            System.out.println("Body: " + body);
            System.out.println("Likes: " + likeCount);
        }

        System.out.println("Total Likes: " + totalLikes);

    }

    public static void searchText(WebDriver driver, By locator, String text) {
        Wrappers.waitForElementToBeVisible(driver, locator, 10);
        driver.findElement(locator).sendKeys(text);
    }

    public static long getViews(WebElement video, By locator) {
        String text = video.findElement(locator).getText();
        return Long.parseLong(text.replaceAll("[^0-9]", ""));
    }

    public static long getTotalViews(WebDriver driver, By videoLocator, By viewLocator) {

        long totalViews = 0;

        List<WebElement> videos = driver.findElements(videoLocator);

        for (WebElement video : videos) {
            long views = getViews(video, viewLocator);
            totalViews += views;
        }

        return totalViews;
    }

    public static void scrollDown(WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500);");
}
}
