import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TrackTests {

    // Test 1: Check the song page title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/track/0VjIjW4GlUZAMYd2vXMi3b");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Song title: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains("Blinding Lights"));
        driver.quit();
    }

    // Test 2: Check the song artist.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/track/0VjIjW4GlUZAMYd2vXMi3b");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("The Weeknd"));
        driver.quit();
    }

    // Test 3: Add a song to the library and restore its original state.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/track/0VjIjW4GlUZAMYd2vXMi3b");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        String before = driver.findElement(By.cssSelector("[data-testid='add-button']")).getAttribute("aria-checked");
        driver.findElement(By.cssSelector("[data-testid='add-button']")).click();
        Thread.sleep(2000);
        String after = driver.findElement(By.cssSelector("[data-testid='add-button']")).getAttribute("aria-checked");
        System.out.println("Saved before: " + before + ", after: " + after);
        driver.findElement(By.cssSelector("[data-testid='add-button']")).click();
        Thread.sleep(2000);
        String restored = driver.findElement(By.cssSelector("[data-testid='add-button']")).getAttribute("aria-checked");
        driver.quit();
        Assert.assertNotEquals(after, before);
        Assert.assertEquals(restored, before);
    }

    // Test 4: Skip to another song while signed in.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/album/4yP0hdKOZPNshxUOjY0cZj");
        driver.manage().window().maximize();
        Thread.sleep(5000);

        driver.findElement(By.xpath("//button[@data-testid='play-button' and @aria-label='Play' and .//span[contains(@class, 'button-icon-only--large')]]")).click();
        Thread.sleep(6000);
        String firstSong = driver.findElement(By.cssSelector("[data-testid='now-playing-widget-v2']")).getAttribute("aria-label");
        System.out.println("Before skipping: " + firstSong);

        driver.findElement(By.cssSelector("[data-testid='control-button-skip-forward']")).click();
        Thread.sleep(5000);
        String nextSong = driver.findElement(By.cssSelector("[data-testid='now-playing-widget-v2']")).getAttribute("aria-label");
        System.out.println("After skipping: " + nextSong);

        driver.findElement(By.cssSelector("[data-testid='control-button-playpause']")).click();
        driver.quit();
        Assert.assertNotEquals(nextSong, firstSong);
    }

    // Test 5: Play and pause a song while signed in.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/track/0VjIjW4GlUZAMYd2vXMi3b");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-testid='user-widget-link']")).isDisplayed());
        driver.findElement(By.xpath("//button[@data-testid='play-button' and @aria-label='Play' and .//span[contains(@class, 'button-icon-only--large')]]")).click();
        Thread.sleep(10000);
        String playerState = driver.findElement(By.cssSelector("[data-testid='control-button-playpause']")).getAttribute("aria-label");
        System.out.println("Player button after playing: " + playerState);

        if (playerState.equals("Pause")) {
            driver.findElement(By.cssSelector("[data-testid='control-button-playpause']")).click();
        }
        Thread.sleep(2000);
        String pausedState = driver.findElement(By.cssSelector("[data-testid='control-button-playpause']")).getAttribute("aria-label");
        System.out.println("Player button after pausing: " + pausedState);
        driver.quit();
        Assert.assertEquals(playerState, "Pause");
        Assert.assertEquals(pausedState, "Play");
    }
}
