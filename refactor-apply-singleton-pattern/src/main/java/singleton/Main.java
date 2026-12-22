public class Main {

    public static void main(String[] args) {

        AppConfig config1 = new AppConfig();
        AppConfig config2 = new AppConfig();
        AppConfig config3 = new AppConfig();

        config1.showConfiguration();
        config2.showConfiguration();
        config3.showConfiguration();

        System.out.println(config1 == config2);
        System.out.println(config2 == config3);
    }
}