package singleton;

public class AppConfig {
    private static AppConfig INSTANCE = null;

    private AppConfig() {
        System.out.println("Creating AppConfig...");
    }

    public static synchronized AppConfig getInstance(){
        if(INSTANCE == null){
            INSTANCE = new AppConfig();
        }
        return INSTANCE;
    }

    public void showConfiguration() {
        System.out.println("Application configuration loaded.");
    }
}