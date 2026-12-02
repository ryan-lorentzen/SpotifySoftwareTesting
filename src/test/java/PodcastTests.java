import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PodcastTests {

    // Test 1: Check the podcast page title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Podcast title: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains("The Joe Rogan Experience"));
        driver.quit();
    }

    // Test 2: Check the podcast host is shown.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("Joe Rogan"));
        driver.quit();
    }

    // Test 3: Check the podcast description.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("The official podcast of comedian Joe Rogan"));
        driver.quit();
    }

    // Test 4: Open an episode from the podcast page.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("a[href*='/episode/']")).click();
        Thread.sleep(6000);
        Assert.assertTrue(driver.getCurrentUrl().contains("/episode/"));
        driver.quit();
    }

    // Test 5: Load more podcast episodes.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        int before = driver.findElements(By.cssSelector("a[href*='/episode/']")).size();
        driver.findElement(By.xpath("//button[normalize-space()='Load more episodes']")).click();
        Thread.sleep(6000);
        int after = driver.findElements(By.cssSelector("a[href*='/episode/']")).size();
        System.out.println("Episodes before: " + before + ", after: " + after);
        Assert.assertTrue(after > before);
        driver.quit();
    }
}
