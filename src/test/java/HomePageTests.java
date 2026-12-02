import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HomePageTests {

    WebDriver driver;
    WebDriver loginDriver;

    @BeforeClass
    public void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + new File("spotify-test-profile").getAbsolutePath());
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        if (loginDriver != null) {
            loginDriver.quit();
        }
        if (driver != null) {
            driver.quit();
        }
    }

    // Test 1: Check the home page title.
    @Test(priority = 1)
    public void test1() throws InterruptedException {
        System.out.println("Test 1");
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Page title: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains("Spotify"));
    }

    // Test 2: Check the home page address.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Address: " + driver.getCurrentUrl());
        Assert.assertEquals(driver.getCurrentUrl(), "https://open.spotify.com/");
    }

    // Test 3: Find the search field.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-testid='search-input']")).isDisplayed());
    }

    // Test 4: Check that the account is signed in.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-testid='user-widget-link']")).isDisplayed());
    }

    // Test 5: Open the login page from the home page.
    @Test(priority = 5)
    public void test5() throws InterruptedException {
        System.out.println("Test 5");
        loginDriver = new ChromeDriver();
        loginDriver.get("https://open.spotify.com/");
        loginDriver.manage().window().maximize();
        Thread.sleep(2000);
        loginDriver.findElement(By.cssSelector("[data-testid='login-button']")).click();
        Thread.sleep(2000);
        String loginPage = loginDriver.getCurrentUrl();
        System.out.println("Login page: " + loginPage);
        Assert.assertTrue(loginPage.contains("accounts.spotify.com"));
    }
}
