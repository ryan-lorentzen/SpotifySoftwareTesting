# SpotifyTesting

An end-to-end testing project for Spotify's public web player using Java, Selenium WebDriver, and TestNG. The eight test classes each contain five tests.

## Test files

- **HomePageTests.java:** Checks the home page and signed-in account. One separate test opens the login page without signing in.
- **SearchTests.java:** Checks the search page, enters and clears text, and searches for and opens a song.
- **ArtistTests.java:** Checks Taylor Swift's page, expands her popular songs, and opens her discography.
- **AlbumTests.java:** Checks the Global Warming album and opens its artist and a song from the track list.
- **PlaylistTests.java:** Checks the Today’s Top Hits playlist and tests saving it to the library and restoring its original state.
- **TrackTests.java:** Checks a song page, adds and removes a song from the library, and tests play, pause, and skip.
- **PodcastTests.java:** Checks The Joe Rogan Experience podcast, opens an episode, and loads more episodes.
- **NavigationTests.java:** Checks navigation between the home, search, and podcast pages, including the browser's back and forward buttons.

## Requirements

- JDK 17 or newer
- Google Chrome
- Internet access for Spotify and the first-time dependency and ChromeDriver downloads

## Dependencies

Maven downloads these dependencies automatically from the versions specified in `pom.xml`:

- **Selenium Java 4.27.0** — controls Chrome and interacts with Spotify.
- **TestNG 7.10.2** — runs the test methods and reports their results.
- Any supporting libraries required by Selenium and TestNG are also downloaded automatically.

The Maven Wrapper downloads **Maven 3.9.9**, and Selenium Manager downloads a compatible **ChromeDriver** when needed. Install JDK 17 or newer and Google Chrome separately; there is no need to download JAR files manually.

## Run the tests

Open the `SpotifyTesting` folder (the folder containing `pom.xml`) in IntelliJ IDEA as a Maven project and select a JDK. IntelliJ will download the dependencies. To run all 40 tests, open `src/test/java/RunAllTests.java` and click the green Run arrow next to `main`. You can also run individual test classes using their green Run arrows.

## Test Account Login
email: rplorentzen1638@eagle.fgcu.edu
password: TestAccountPassword!

To save a signed-in session, open `src/test/java/SignInToSpotify.java` in IntelliJ and click the green Run arrow next to `main`. Sign in and complete any verification in the Chrome window, then click the Run console and press Enter to close Chrome. The session is stored in the `spotify-test-profile` folder, which is excluded from Git.

The tests use the saved session, except the login-page test, which opens a fresh browser. If Spotify signs the account out later, run `SignInToSpotify` again. Close the setup Chrome window before running the tests, and run the tests one at a time because Chrome cannot share one profile between simultaneous windows.

The tests use basic Selenium commands, plus `ChromeOptions` to reuse the signed-in browser profile, `getAttribute()` to check button states, and `findElements().size()` to count songs or episodes. TestNG assertions compare the expected and actual results.
