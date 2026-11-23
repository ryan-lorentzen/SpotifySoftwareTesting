import org.testng.TestNG;

public class RunAllTests {

    public static void main(String[] args) {
        TestNG testng = new TestNG();
        testng.setTestClasses(new Class[] {
            HomePageTests.class,
            SearchTests.class,
            ArtistTests.class,
            AlbumTests.class,
            PlaylistTests.class,
            TrackTests.class,
            PodcastTests.class,
            NavigationTests.class
        });
        testng.run();
    }
}
