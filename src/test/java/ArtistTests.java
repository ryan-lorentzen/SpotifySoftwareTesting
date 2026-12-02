import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ArtistTests {

    // Test 1: Check the artist page title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/artist/06HL4z0CvFAxyc27GXpf02");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Artist title: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains("Taylor Swift"));
        driver.quit();
    }

    // Test 2: Check the artist name on the page.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/artist/06HL4z0CvFAxyc27GXpf02");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("Taylor Swift"));
        driver.quit();
    }

    // Test 3: Check the monthly listener information.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/artist/06HL4z0CvFAxyc27GXpf02");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("monthly listeners"));
        driver.quit();
    }

    // Test 4: Expand the artist's popular songs.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/artist/06HL4z0CvFAxyc27GXpf02");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        int before = driver.findElements(By.cssSelector("a[href*='/track/']")).size();
        driver.findElement(By.xpath("//button[normalize-space()='See more']")).click();
        Thread.sleep(2000);
        int after = driver.findElements(By.cssSelector("a[href*='/track/']")).size();
        driver.quit();
        System.out.println("Songs before: " + before + ", after: " + after);
        Assert.assertTrue(after > before);
    }

    // Test 5: Open the artist's discography.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/artist/06HL4z0CvFAxyc27GXpf02");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.linkText("Discography")).click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getCurrentUrl().contains("/discography"));
        driver.quit();
    }
}
