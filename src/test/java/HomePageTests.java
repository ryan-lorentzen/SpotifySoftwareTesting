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

public class HomePageTests {

    WebDriver driver;
    WebDriver loginDriver;

    @BeforeClass
    public void openBrowser() {
        System.out.println("HomePageTests");
        ChromeOptions options = new ChromeOptions();
        String profilePath = new File("spotify-test-profile").getAbsolutePath();
        System.out.println("Spotify test profile: " + profilePath);
        options.addArguments("--user-data-dir=" + profilePath);
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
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
        boolean titleCorrect = driver.getTitle().contains("Spotify");
        System.out.println("Title contains Spotify: " + titleCorrect);
        Assert.assertTrue(titleCorrect);
    }

    // Test 2: Check the home page address.
    @Test(priority = 2)
    public void test2() throws InterruptedException {
        System.out.println("Test 2");
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        System.out.println("Address: " + driver.getCurrentUrl());
        String address = driver.getCurrentUrl();
        System.out.println("Expected home address; actual: " + address);
        Assert.assertEquals(address, "https://open.spotify.com/");
    }

    // Test 3: Find the search field.
    @Test(priority = 3)
    public void test3() throws InterruptedException {
        System.out.println("Test 3");
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        boolean searchVisible = driver.findElement(By.cssSelector("[data-testid='search-input']")).isDisplayed();
        System.out.println("Search field visible: " + searchVisible);
        Assert.assertTrue(searchVisible);
    }

    // Test 4: Check that Your Library is displayed.
    @Test(priority = 4)
    public void test4() throws InterruptedException {
        System.out.println("Test 4");
        driver.get("https://open.spotify.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        boolean libraryVisible = driver.findElement(By.xpath("//*[normalize-space()='Your Library']")).isDisplayed();
        System.out.println("Your Library visible: " + libraryVisible);
        Assert.assertTrue(libraryVisible);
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
        boolean loginPageCorrect = loginPage.contains("accounts.spotify.com");
        System.out.println("Spotify login page opened: " + loginPageCorrect);
        Assert.assertTrue(loginPageCorrect);
    }
}
