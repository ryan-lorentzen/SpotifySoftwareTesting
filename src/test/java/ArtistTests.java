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

public class ArtistTests {

    WebDriver driver;

    @BeforeClass
    public void openBrowser() {
        System.out.println("ArtistTests");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
            driver.quit();
    }

    // Test 1: Check the artist page title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        driver.get("https://open.spotify.com/artist/06HL4z0CvFAxyc27GXpf02");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Artist title: " + driver.getTitle());
        boolean titleCorrect = driver.getTitle().contains("Taylor Swift");
        System.out.println("Title contains Taylor Swift: " + titleCorrect);
        Assert.assertTrue(titleCorrect);
    }

    // Test 2: Check the artist name on the page.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        driver.get("https://open.spotify.com/artist/06HL4z0CvFAxyc27GXpf02");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        boolean artistDisplayed = driver.findElement(By.tagName("body")).getText().contains("Taylor Swift");
        System.out.println("Taylor Swift displayed: " + artistDisplayed);
        Assert.assertTrue(artistDisplayed);
    }

    // Test 3: Check the monthly listener information.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        driver.get("https://open.spotify.com/artist/06HL4z0CvFAxyc27GXpf02");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        boolean listenersDisplayed = driver.findElement(By.tagName("body")).getText().contains("monthly listeners");
        System.out.println("Monthly listeners displayed: " + listenersDisplayed);
        Assert.assertTrue(listenersDisplayed);
    }

    // Test 4: Expand the artist's popular songs.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        driver.get("https://open.spotify.com/artist/06HL4z0CvFAxyc27GXpf02");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        int before = driver.findElements(By.cssSelector("a[href*='/track/']")).size();
        System.out.println("Songs before: " + before);
        driver.findElement(By.xpath("//button[normalize-space()='See more']")).click();
        Thread.sleep(2000);
        int after = driver.findElements(By.cssSelector("a[href*='/track/']")).size();
        System.out.println("Songs after: " + after);
        System.out.println("More songs displayed: " + (after > before));
        Assert.assertTrue(after > before);
    }

    // Test 5: Open the artist's discography.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        driver.get("https://open.spotify.com/artist/06HL4z0CvFAxyc27GXpf02");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.linkText("Discography")).click();
        Thread.sleep(2000);
        boolean discographyOpened = driver.getCurrentUrl().contains("/discography");
        System.out.println("Discography opened: " + discographyOpened);
        Assert.assertTrue(discographyOpened);
    }
}
