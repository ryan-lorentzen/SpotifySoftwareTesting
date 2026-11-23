import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlbumTests {

    // Test 1: Check the album page title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/album/4aawyAB9vmqN3uQ7FjRGTy");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Album title: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains("Global Warming"));
        driver.quit();
    }

    // Test 2: Check the album artist.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/album/4aawyAB9vmqN3uQ7FjRGTy");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("Pitbull"));
        driver.quit();
    }

    // Test 3: Check the album release year.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        WebDriver driver = new ChromeDriver();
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
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/album/4aawyAB9vmqN3uQ7FjRGTy");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("18 songs"));
        driver.quit();
    }

    // Test 5: Find a song in the album track list.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/album/4aawyAB9vmqN3uQ7FjRGTy");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("Feel This Moment"));
        driver.quit();
    }
}
