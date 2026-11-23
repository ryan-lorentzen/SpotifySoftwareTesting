import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PodcastTests {

    // Test 1: Check the podcast page title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Podcast title: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains("The Joe Rogan Experience"));
        driver.quit();
    }

    // Test 2: Check the podcast host is shown.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("Joe Rogan"));
        driver.quit();
    }

    // Test 3: Check the podcast description.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("The official podcast of comedian Joe Rogan"));
        driver.quit();
    }

    // Test 4: Check the podcast episode list.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("All Episodes"));
        driver.quit();
    }

    // Test 5: Check that related podcasts are displayed.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/show/4rOoJ6Egrf8K2IrywzwOMk");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("More podcasts like this"));
        driver.quit();
    }
}
