import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ArtistTests {

    // Test 1: Check the artist page title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        WebDriver driver = new ChromeDriver();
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
        WebDriver driver = new ChromeDriver();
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
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/artist/06HL4z0CvFAxyc27GXpf02");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("monthly listeners"));
        driver.quit();
    }

    // Test 4: Check the popular songs section.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/artist/06HL4z0CvFAxyc27GXpf02");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("Popular"));
        driver.quit();
    }

    // Test 5: Check the discography section.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/artist/06HL4z0CvFAxyc27GXpf02");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("Discography"));
        driver.quit();
    }
}
