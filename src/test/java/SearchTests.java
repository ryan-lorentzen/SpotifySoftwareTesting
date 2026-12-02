import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTests {

    // Test 1: Open the search page and check its title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/search");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Page title: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains("Search"));
        driver.quit();
    }

    // Test 2: Enter an artist name into search.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/search");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("[data-testid='search-input']")).sendKeys("Taylor Swift");
        Assert.assertEquals(driver.findElement(By.cssSelector("[data-testid='search-input']")).getAttribute("value"), "Taylor Swift");
        driver.quit();
    }

    // Test 3: Search for a song and open it while signed in.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/search");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-testid='user-widget-link']")).isDisplayed());
        driver.findElement(By.cssSelector("[data-testid='search-input']")).sendKeys("Blinding Lights The Weeknd", Keys.ENTER);
        Thread.sleep(5000);
        driver.findElement(By.xpath("//a[contains(@href, '/track/') and normalize-space()='Blinding Lights']")).click();
        Thread.sleep(2000);
        System.out.println("Song page: " + driver.getCurrentUrl());
        Assert.assertTrue(driver.getCurrentUrl().contains("/track/"));
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("The Weeknd"));
        driver.quit();
    }

    // Test 4: Clear a search using the clear button.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/search");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("[data-testid='search-input']")).sendKeys("music");
        driver.findElement(By.cssSelector("[data-testid='clear-button']")).click();
        Assert.assertEquals(driver.findElement(By.cssSelector("[data-testid='search-input']")).getAttribute("value"), "");
        driver.quit();
    }

    // Test 5: Check the browse categories on the search page.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/search");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("Browse all"));
        driver.quit();
    }
}
