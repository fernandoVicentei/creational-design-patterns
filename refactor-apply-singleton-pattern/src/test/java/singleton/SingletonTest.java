package singleton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AppConfigTest {

    @Test
    void shouldReturnSameInstance() {

        AppConfig config1 = AppConfig.getInstance();
        AppConfig config2 = AppConfig.getInstance();

        assertSame(config1, config2);
    }

    @Test
    void shouldReturnSameInstanceAfterMultipleCalls() {

        AppConfig config1 = AppConfig.getInstance();
        AppConfig config2 = AppConfig.getInstance();
        AppConfig config3 = AppConfig.getInstance();
        AppConfig config4 = AppConfig.getInstance();

        assertSame(config1, config2);
        assertSame(config2, config3);
        assertSame(config3, config4);
    }
}