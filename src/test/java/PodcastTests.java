import java.io.File;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class PodcastTests {

    WebDriver driver;

    @BeforeClass
    public void openBrowser() {
        System.out.println("PodcastTests");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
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

    // Test 1: Check the podcast page title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Podcast title: " + driver.getTitle());
        boolean titleCorrect = driver.getTitle().contains("The Joe Rogan Experience");
        System.out.println("Podcast title is correct: " + titleCorrect);
        Assert.assertTrue(titleCorrect);
    }

    // Test 2: Check the podcast host is shown.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        boolean hostDisplayed = driver.findElement(By.tagName("body")).getText().contains("Joe Rogan");
        System.out.println("Podcast host displayed: " + hostDisplayed);
        Assert.assertTrue(hostDisplayed);
    }

    // Test 3: Check the podcast description.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        boolean descriptionDisplayed = driver.findElement(By.tagName("body")).getText().contains("The official podcast of comedian Joe Rogan");
        System.out.println("Podcast description displayed: " + descriptionDisplayed);
        Assert.assertTrue(descriptionDisplayed);
    }

    // Test 4: Open an episode from the podcast page.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("a[href*='/episode/']")).click();
        Thread.sleep(6000);
        boolean episodeOpened = driver.getCurrentUrl().contains("/episode/");
        System.out.println("Podcast episode opened: " + episodeOpened);
        Assert.assertTrue(episodeOpened);
    }

    // Test 5: Load more podcast episodes.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        int before = driver.findElements(By.cssSelector("a[href*='/episode/']")).size();
        System.out.println("Episodes before: " + before);
        driver.findElement(By.xpath("//button[normalize-space()='Load more episodes']")).click();
        Thread.sleep(6000);
        int after = driver.findElements(By.cssSelector("a[href*='/episode/']")).size();
        System.out.println("Episodes after: " + after);
        System.out.println("More episodes displayed: " + (after > before));
        Assert.assertTrue(after > before);
    }
}
