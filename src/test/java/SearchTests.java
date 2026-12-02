import java.io.File;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SearchTests {

    WebDriver driver;

    @BeforeClass
    public void openBrowser() {
        System.out.println("SearchTests");
        ChromeOptions options = new ChromeOptions();
        String profilePath = new File("spotify-test-profile").getAbsolutePath();
        System.out.println("Spotify test profile: " + profilePath);
        options.addArguments("--user-data-dir=" + profilePath);
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Test 1: Open the search page and check its title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        driver.get("https://open.spotify.com/search");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Page title: " + driver.getTitle());
        boolean titleCorrect = driver.getTitle().contains("Search");
        System.out.println("Search page title is correct: " + titleCorrect);
        Assert.assertTrue(titleCorrect);
    }

    // Test 2: Enter an artist name into search.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        driver.get("https://open.spotify.com/search");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("[data-testid='search-input']")).sendKeys("Taylor Swift");
        String searchText = driver.findElement(By.cssSelector("[data-testid='search-input']")).getAttribute("value");
        System.out.println("Expected Taylor Swift; actual search: " + searchText);
        Assert.assertEquals(searchText, "Taylor Swift");
    }

    // Test 3: Search for a song and open it while signed in.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        driver.get("https://open.spotify.com/search");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("[data-testid='search-input']")).sendKeys("Blinding Lights The Weeknd", Keys.ENTER);
        Thread.sleep(5000);
        driver.findElement(By.xpath("//a[contains(@href, '/track/') and normalize-space()='Blinding Lights']")).click();
        Thread.sleep(2000);
        System.out.println("Song page: " + driver.getCurrentUrl());
        boolean trackOpened = driver.getCurrentUrl().contains("/track/");
        System.out.println("Song page opened: " + trackOpened);
        Assert.assertTrue(trackOpened);
        boolean artistDisplayed = driver.findElement(By.tagName("body")).getText().contains("The Weeknd");
        System.out.println("The Weeknd displayed: " + artistDisplayed);
        Assert.assertTrue(artistDisplayed);
    }

    // Test 4: Clear a search using the clear button.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        driver.get("https://open.spotify.com/search");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("[data-testid='search-input']")).sendKeys("music");
        driver.findElement(By.cssSelector("[data-testid='clear-button']")).click();
        String searchText = driver.findElement(By.cssSelector("[data-testid='search-input']")).getAttribute("value");
        System.out.println("Search field is empty: " + searchText.isEmpty());
        Assert.assertEquals(searchText, "");
    }

    // Test 5: Check the browse categories on the search page.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        driver.get("https://open.spotify.com/search");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        boolean browseDisplayed = driver.findElement(By.tagName("body")).getText().contains("Browse all");
        System.out.println("Browse all displayed: " + browseDisplayed);
        Assert.assertTrue(browseDisplayed);
    }
}
