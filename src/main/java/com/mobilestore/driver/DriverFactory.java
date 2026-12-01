package com.mobilestore.driver;

import com.mobilestore.config.ConfigReader;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;

/**
 * Creates and holds one WebDriver per thread so tests can run in parallel, emulating a phone:
 * Chrome and Edge get Chromium's mobile emulation (device metrics, pixel ratio, touch, mobile user agent),
 * Firefox only gets the phone-sized window. Selenium Manager downloads the matching driver automatically.
 */
public final class DriverFactory {

    private static final Logger LOG = LoggerFactory.getLogger(DriverFactory.class);
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver not initialised for this thread. Call initDriver() first.");
        }
        return driver;
    }

    public static boolean hasDriver() {
        return DRIVER.get() != null;
    }

    public static void initDriver() {
        String browser = ConfigReader.get("browser").toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless");
        boolean mobile = ConfigReader.getBoolean("mobile.emulation");
        LOG.info("Starting {} (headless={}, mobile emulation={})", browser, headless, mobile);

        WebDriver driver = switch (browser) {
            case "chrome" -> new ChromeDriver(withMobile(chromeOptions(headless), mobile));
            case "edge" -> new EdgeDriver(withMobile(edgeOptions(headless), mobile));
            case "firefox" -> new FirefoxDriver(firefoxOptions(headless));
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        };

        if (mobile) {
            // The window must be at least as large as the emulated viewport; the emulation sets the real size.
            driver.manage().window().setSize(new Dimension(
                    ConfigReader.getInt("mobile.width") + 100, ConfigReader.getInt("mobile.height") + 150));
        } else {
            driver.manage().window().setSize(new Dimension(
                    ConfigReader.getInt("window.width"), ConfigReader.getInt("window.height")));
        }
        DRIVER.set(driver);
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }

    /** Chromium mobile emulation: the same mechanism as Chrome DevTools' device toolbar. */
    private static <T extends ChromiumOptions<T>> T withMobile(T options, boolean mobile) {
        if (mobile) {
            Map<String, Object> deviceMetrics = Map.of(
                    "width", ConfigReader.getInt("mobile.width"),
                    "height", ConfigReader.getInt("mobile.height"),
                    "pixelRatio", Double.parseDouble(ConfigReader.get("mobile.pixel.ratio")),
                    "touch", true);
            options.setExperimentalOption("mobileEmulation", Map.of(
                    "deviceMetrics", deviceMetrics,
                    "userAgent", ConfigReader.get("mobile.user.agent")));
        }
        return options;
    }

    private static ChromeOptions chromeOptions(boolean headless) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments(commonChromiumArgs());
        if (headless) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private static EdgeOptions edgeOptions(boolean headless) {
        EdgeOptions options = new EdgeOptions();
        options.addArguments(commonChromiumArgs());
        if (headless) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private static FirefoxOptions firefoxOptions(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();
        if (headless) {
            options.addArguments("-headless");
        }
        return options;
    }

    private static List<String> commonChromiumArgs() {
        return List.of(
                "--disable-gpu",
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--disable-notifications",
                "--remote-allow-origins=*");
    }
}
