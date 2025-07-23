package apTests;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TestCases {
    RemoteWebDriver driver;

    public TestCases() throws MalformedURLException {
        System.out.println("Constructor: TestCases");

        final DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(BrowserType.CHROME);
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);

        // Maximize browser and set wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();
    }

    // Test Case 01 - Verify homepage URL
    public void testCase01() throws InterruptedException {
        System.out.println("Start Test case: testCase01");
        driver.get("https://www.amazon.in/");
        Thread.sleep(3000); // Allow time for page load and manual captcha

        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("amazon")) {
            System.out.println("PASS: Amazon homepage URL is correct.");
        } else {
            System.out.println("FAIL: URL does not contain 'amazon'. Found: " + currentUrl);
        }

        System.out.println("End Test case: testCase01");
    }

    // Test Case 02 - Search product and verify result
    public void testCase02() throws InterruptedException {
        System.out.println("Start Test case: testCase02");
        driver.get("https://www.amazon.in/");
        Thread.sleep(3000);

        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.sendKeys("laptop");

        WebElement searchBtn = driver.findElement(By.id("nav-search-submit-button"));
        searchBtn.click();

        Thread.sleep(5000);

        List<WebElement> results = driver.findElements(By.cssSelector("span.a-size-medium"));

        boolean found = false;
        for (WebElement result : results) {
            if (result.getText().toLowerCase().contains("laptop")) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("PASS: At least one product contains the search term.");
        } else {
            System.out.println("FAIL: No search results contain the search term.");
        }

        System.out.println("End Test case: testCase02");
    }

    // Test Case 03 - Navigation menu
    public void testCase03() throws InterruptedException {
        System.out.println("Start Test case: testCase03");
        driver.get("https://www.amazon.in/");
        Thread.sleep(3000);

        // Click on 'Electronics' from the nav bar
        WebElement electronics = driver.findElement(By.linkText("Electronics"));
        electronics.click();

        Thread.sleep(5000);

        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.toLowerCase().contains("electronics")) {
            System.out.println("PASS: Navigated to Electronics section.");
        } else {
            System.out.println("FAIL: URL does not contain 'electronics'. Found: " + currentUrl);
        }

        System.out.println("End Test case: testCase03");
    }
}
