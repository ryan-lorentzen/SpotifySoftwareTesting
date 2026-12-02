import java.io.File;
import java.util.Scanner;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SignInToSpotify {

    public static void main(String[] args) {
        String profilePath = new File("spotify-test-profile").getAbsolutePath();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + profilePath);

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://open.spotify.com/");

        System.out.println("Sign in to the test account in the Chrome window.");
        System.out.println("Complete any verification, then press Enter here.");
        Scanner input = new Scanner(System.in);
        input.nextLine();
        driver.quit();
        System.out.println("Chrome closed. Your test profile was saved at: " + profilePath);
    }
}
