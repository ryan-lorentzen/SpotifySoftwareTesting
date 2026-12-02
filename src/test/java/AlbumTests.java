import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlbumTests {

    // Test 1: Check the album page title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/album/4aawyAB9vmqN3uQ7FjRGTy");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Album title: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains("Global Warming"));
        driver.quit();
    }

    // Test 2: Open the artist from the album page.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/album/4aawyAB9vmqN3uQ7FjRGTy");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.linkText("Pitbull")).click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getCurrentUrl().contains("/artist/0TnOYISbd1XYRBk9myaseg"));
        driver.quit();
    }

    // Test 3: Check the album release year.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/album/4aawyAB9vmqN3uQ7FjRGTy");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("2012"));
        driver.quit();
    }

    // Test 4: Check the album song count.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/album/4aawyAB9vmqN3uQ7FjRGTy");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("18 songs"));
        driver.quit();
    }

    // Test 5: Open a song from the album track list.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://open.spotify.com/album/4aawyAB9vmqN3uQ7FjRGTy");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.linkText("Feel This Moment (feat. Christina Aguilera)")).click();
        Thread.sleep(5000);
        String songPage = driver.getCurrentUrl();
        String pageText = driver.findElement(By.tagName("body")).getText();
        System.out.println("Song page: " + songPage);
        driver.quit();
        Assert.assertNotEquals(songPage, "https://open.spotify.com/album/4aawyAB9vmqN3uQ7FjRGTy");
        Assert.assertTrue(pageText.contains("Feel This Moment"));
    }
}
