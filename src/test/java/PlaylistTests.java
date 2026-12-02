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

public class PlaylistTests {

    WebDriver driver;

    @BeforeClass
    public void openBrowser() {
        System.out.println("PlaylistTests");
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

    // Test 1: Check the public playlist page title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        driver.get("https://open.spotify.com/playlist/37i9dQZF1DXcBWIGoYBM5M");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Playlist title: " + driver.getTitle());
        boolean titleCorrect = driver.getTitle().contains("Top Hits");
        System.out.println("Title contains Top Hits: " + titleCorrect);
        Assert.assertTrue(titleCorrect);
    }

    // Test 2: Check that the playlist is public.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        driver.get("https://open.spotify.com/playlist/37i9dQZF1DXcBWIGoYBM5M");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        boolean publicPlaylist = driver.findElement(By.tagName("body")).getText().contains("Public Playlist");
        System.out.println("Public Playlist displayed: " + publicPlaylist);
        Assert.assertTrue(publicPlaylist);
    }

    // Test 3: Check the playlist song count.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        driver.get("https://open.spotify.com/playlist/37i9dQZF1DXcBWIGoYBM5M");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        boolean countDisplayed = driver.findElement(By.tagName("body")).getText().contains("50 songs");
        System.out.println("Playlist shows 50 songs: " + countDisplayed);
        Assert.assertTrue(countDisplayed);
    }

    // Test 4: Check the playlist has a track list.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        driver.get("https://open.spotify.com/playlist/37i9dQZF1DXcBWIGoYBM5M");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        boolean titleDisplayed = driver.findElement(By.tagName("body")).getText().contains("Title");
        System.out.println("Track list title displayed: " + titleDisplayed);
        Assert.assertTrue(titleDisplayed);
    }

    // Test 5: Save a playlist and then remove it from the library.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        driver.get("https://open.spotify.com/playlist/37i9dQZF1DXcBWIGoYBM5M");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        String originalState = driver.findElement(By.cssSelector("[data-testid='add-button']")).getAttribute("aria-label");
        System.out.println("Playlist button before: " + originalState);
        driver.findElement(By.cssSelector("[data-testid='add-button']")).click();
        Thread.sleep(2000);
        String changedState = driver.findElement(By.cssSelector("[data-testid='add-button']")).getAttribute("aria-label");
        System.out.println("Playlist button after: " + changedState);
        driver.findElement(By.cssSelector("[data-testid='add-button']")).click();
        Thread.sleep(2000);
        String restoredState = driver.findElement(By.cssSelector("[data-testid='add-button']")).getAttribute("aria-label");
        System.out.println("Playlist state changed: " + !changedState.equals(originalState));
        Assert.assertNotEquals(changedState, originalState);
        System.out.println("Playlist state restored: " + restoredState.equals(originalState));
        Assert.assertEquals(restoredState, originalState);
    }
}
