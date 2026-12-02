import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTests {

    // Test 1: Check the home page title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Page title: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains("Spotify"));
        driver.quit();
    }

    // Test 2: Check the home page address.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Address: " + driver.getCurrentUrl());
        Assert.assertEquals(driver.getCurrentUrl(), "https://open.spotify.com/");
        driver.quit();
    }

    // Test 3: Find the search field.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-testid='search-input']")).isDisplayed());
        driver.quit();
    }

    // Test 4: Find the library heading.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.xpath("//h1[normalize-space()='Your Library']")).isDisplayed());
        driver.quit();
    }

    // Test 5: Open the login page from the home page.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        WebDriver driver = new ChromeDriver();
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("[data-testid='login-button']")).click();
        Thread.sleep(2000);
        System.out.println("Login page: " + driver.getCurrentUrl());
        Assert.assertTrue(driver.getCurrentUrl().contains("accounts.spotify.com"));
        driver.quit();
    }
}
