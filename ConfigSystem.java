class AppConfig {
    static String appName;
    static String version;
    static int maxUserSessions;

    static {
        appName = "EduPortal";
        version = "2.5";
        maxUserSessions = 500;
        System.out.println("Configuration initialized.");
    }

    static void displayConfig() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Max User Sessions: " + maxUserSessions);
    }

    static boolean isVersionSupported(String inputVersion) {
        return version.equals(inputVersion);
    }
}

public class ConfigSystem {
    public static void main(String[] args) {
        System.out.println("--- Application Details ---");
        AppConfig.displayConfig();

        System.out.println("\n--- Version Check ---");
        String v1 = "2.5";
        String v2 = "1.0";

        System.out.println("Is version " + v1 + " supported? " + AppConfig.isVersionSupported(v1));
        System.out.println("Is version " + v2 + " supported? " + AppConfig.isVersionSupported(v2));

        System.out.println("\n--- Accessing Details Again ---");
        AppConfig.displayConfig();
    }
}