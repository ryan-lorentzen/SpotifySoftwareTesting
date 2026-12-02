import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTests {

    // Test 1: Use the home button from the search page.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/search");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("[data-testid='home-button']")).click();
        Thread.sleep(2000);
        Assert.assertEquals(driver.getCurrentUrl(), "https://open.spotify.com/");
        driver.quit();
    }

    // Test 2: Open search using the browse button.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("[data-testid='browse-button']")).click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getCurrentUrl().contains("/search"));
        driver.quit();
    }

    // Test 3: Open podcast browsing from the library.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.linkText("Browse podcasts")).click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getCurrentUrl().contains("/genre/podcasts"));
        driver.quit();
    }

    // Test 4: Navigate back from search to the home page.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("https://open.spotify.com/search");
        driver.navigate().back();
        Thread.sleep(2000);
        Assert.assertEquals(driver.getCurrentUrl(), "https://open.spotify.com/");
        driver.quit();
    }

    // Test 5: Navigate forward to the search page again.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("https://open.spotify.com/search");
        driver.navigate().back();
        driver.navigate().forward();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getCurrentUrl().contains("/search"));
        driver.quit();
    }
}
