import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PlaylistTests {

    // Test 1: Check the public playlist page title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/playlist/37i9dQZF1DXcBWIGoYBM5M");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Playlist title: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains("Top Hits"));
        driver.quit();
    }

    // Test 2: Check that the playlist is public.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/playlist/37i9dQZF1DXcBWIGoYBM5M");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("Public Playlist"));
        driver.quit();
    }

    // Test 3: Check the playlist song count.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/playlist/37i9dQZF1DXcBWIGoYBM5M");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("50 songs"));
        driver.quit();
    }

    // Test 4: Check the playlist has a track list.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/playlist/37i9dQZF1DXcBWIGoYBM5M");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("Title"));
        driver.quit();
    }

    // Test 5: Save a playlist and then remove it from the library.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/playlist/37i9dQZF1DXcBWIGoYBM5M");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        String originalState = driver.findElement(By.cssSelector("[data-testid='add-button']")).getAttribute("aria-label");
        driver.findElement(By.cssSelector("[data-testid='add-button']")).click();
        Thread.sleep(2000);
        String changedState = driver.findElement(By.cssSelector("[data-testid='add-button']")).getAttribute("aria-label");
        System.out.println("Playlist button before: " + originalState + ", after: " + changedState);
        driver.findElement(By.cssSelector("[data-testid='add-button']")).click();
        Thread.sleep(2000);
        String restoredState = driver.findElement(By.cssSelector("[data-testid='add-button']")).getAttribute("aria-label");
        driver.quit();
        Assert.assertNotEquals(changedState, originalState);
        Assert.assertEquals(restoredState, originalState);
    }
}
