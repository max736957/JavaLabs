package demo;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.testcontainers.junit.jupiter.*;
import org.testcontainers.selenium.BrowserWebDriverContainer;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

@Testcontainers
class SeleniumTest {
    @Container static BrowserWebDriverContainer chrome =
        new BrowserWebDriverContainer(
            "selenium/standalone-chrome:4.51.0-20261010");

    @Test void checkTheSiteOut() {
        var driver = new RemoteWebDriver(
            chrome.getSeleniumAddress(), new ChromeOptions());
        try {
            driver.get("data:text/html,<h1>University</h1>");
            WebElement title = driver.findElement(By.tagName("h1"));
            assertEquals("University", title.getText());
        } finally { driver.quit(); }
    }
}
