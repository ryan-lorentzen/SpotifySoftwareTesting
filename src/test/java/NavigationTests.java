import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class NavigationTests {

    WebDriver driver;

    @BeforeClass
    public void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Test 1: Use the home button from the search page.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        driver.get("https://open.spotify.com/search");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("[data-testid='home-button']")).click();
        Thread.sleep(2000);
        Assert.assertEquals(driver.getCurrentUrl(), "https://open.spotify.com/");
    }

    // Test 2: Open search using the browse button.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("[data-testid='browse-button']")).click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getCurrentUrl().contains("/search"));
    }

    // Test 3: Open podcast browsing from the library.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.linkText("Browse podcasts")).click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getCurrentUrl().contains("/genre/podcasts"));
    }

    // Test 4: Navigate back from search to the home page.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("https://open.spotify.com/search");
        driver.navigate().back();
        Thread.sleep(2000);
        Assert.assertEquals(driver.getCurrentUrl(), "https://open.spotify.com/");
    }

    // Test 5: Navigate forward to the search page again.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("https://open.spotify.com/search");
        driver.navigate().back();
        driver.navigate().forward();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getCurrentUrl().contains("/search"));
    }
}
