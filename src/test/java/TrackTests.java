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
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/track/4uLU6hMCjMI75M1A2tKUQC");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Song title: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains("Never Gonna Give You Up"));
        driver.quit();
    }

    // Test 2: Check the song artist.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/track/4uLU6hMCjMI75M1A2tKUQC");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("Rick Astley"));
        driver.quit();
    }

    // Test 3: Check the album listed for the song.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/track/4uLU6hMCjMI75M1A2tKUQC");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("Whenever You Need Somebody"));
        driver.quit();
    }

    // Test 4: Check the song duration.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/track/4uLU6hMCjMI75M1A2tKUQC");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("3:33"));
        driver.quit();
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
        Thread.sleep(5000);
        String playerState = driver.findElement(By.cssSelector("[data-testid='control-button-playpause']")).getAttribute("aria-label");
        System.out.println("Player button after playing: " + playerState);
        Assert.assertEquals(playerState, "Pause");

        driver.findElement(By.cssSelector("[data-testid='control-button-playpause']")).click();
        Thread.sleep(2000);
        playerState = driver.findElement(By.cssSelector("[data-testid='control-button-playpause']")).getAttribute("aria-label");
        System.out.println("Player button after pausing: " + playerState);
        Assert.assertEquals(playerState, "Play");
        driver.quit();
    }
}
