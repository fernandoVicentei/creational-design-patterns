package singleton;

public class AppConfig {

    public AppConfig() {
        System.out.println("Creating AppConfig...");
    }

    public void showConfiguration() {
        System.out.println("Application configuration loaded.");
    }
}