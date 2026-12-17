class AppConfig {
    private static final String APPLICATION_NAME = "CampusConnect";
    private static final String VERSION = "2.1";
    private static final int MAX_USER_SESSIONS = 500;
    static { System.out.println("Application configuration initialized."); }
    static void displayConfiguration() {
        System.out.println("Application: " + APPLICATION_NAME);
        System.out.println("Version: " + VERSION);
        System.out.println("Maximum user sessions: " + MAX_USER_SESSIONS);
    }
    static boolean supportsVersion(String version) { return VERSION.equals(version); }
}
public class Q4ApplicationConfiguration {
    public static void main(String[] args) {
        AppConfig.displayConfiguration();
        System.out.println("Supports 2.1? " + AppConfig.supportsVersion("2.1"));
        System.out.println("Supports 3.0? " + AppConfig.supportsVersion("3.0"));
    }
}
