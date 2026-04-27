package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    Wrappers wp;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */

    @Test
    public void testCase01() {

        wp = new Wrappers(driver);

        wp.openURL("https://www.flipkart.com/");

        wp.closePopUp(By.className("b3wTlE"));

        wp.enterText(By.name("q"), "Washing Machine");

        wp.pressEnter(By.name("q"));

        wp.sleep(5000);

        List<WebElement> ratings = wp.getElements(By.xpath("//div[text()='Popularity']"));

        int count = 0;

        for (WebElement r : ratings) {
            try {
                double rating = Double.parseDouble(r.getText());

                if (rating <= 4.0) {

                    count++;
                }

            } catch (Exception e) {
                // e.getMessage();
            }

            System.out.println("Items with rating <= 4: " + count);
        }

    }

    @Test
    public void testCase02() {
        wp.openURL("https://www.flipkart.com");

        wp.closePopUp(By.xpath("//button[contains(text(),'✕')]"));

        wp.enterText(By.name("q"), "iPhone");
        wp.pressEnter(By.name("q"));

        wp.sleep(5000);

        List<WebElement> titles = wp.getElements(By.xpath("//div[@class='RG5Slk']"));

        List<WebElement> discounts = wp.getElements(By.xpath("//div[@class='HQe8jr']//span"));

        for (int i = 0; i < titles.size(); i++) {
            try {
                String discountText = discounts.get(i).getText().replace("% off", "").trim();
                int discount = Integer.parseInt(discountText);

                if (discount > 17) {
                    System.out.println(titles.get(i).getText() + " -> " + discount + "% off");
                }

            } catch (Exception e) {

            }
        }
    }

    @Test
    public void testCase03() {
        wp.openURL("https://www.flipkart.com");

        wp.closePopUp(By.xpath("//button[contains(text(),'✕')]"));

        wp.enterText(By.name("q"), "Coffee Mug");
        wp.pressEnter(By.name("q"));

        wp.sleep(5000);

        //wp.click(By.xpath("wp.click(By.xpath(\"//div[contains(text(),'4') and contains(text(),'above')]\"));
        wp.click(By.xpath("//div[contains(text(),'4') and contains(text(),'above')]"));
        wp.sleep(5000);

        List<WebElement> titles = wp.getElements(By.xpath("//a[@class='pIpigb']"));

        List<WebElement> reviews = wp.getElements(By.xpath("//span[@class='PvbNMB']"));

        List<WebElement> images = wp.getElements(By.xpath("//img[@class='UCc1lI']"));

        Map<Integer, Integer> reviewMap = new HashMap<>();

        for (int i = 0; i < reviews.size(); i++) {

            try {
                String text = reviews.get(i).getText();
                String reviewCount = text.split("&")[1].replaceAll("[^0-9]", "");
                int count = Integer.parseInt(reviewCount);

                reviewMap.put(count, i);

            } catch (Exception e) {

            }
        }
        List<Integer> sorted = new ArrayList<>(reviewMap.keySet());
        Collections.sort(sorted, Collections.reverseOrder());

        int printed = 0;

        for (int key : sorted) {

            int index = reviewMap.get(key);

            System.out.println("Title: " + titles.get(index).getText());
            System.out.println("Image URL: " + images.get(index).getAttribute("src"));
            System.out.println("Reviews: " + key);
            System.out.println("----------------------");

            printed++;
            if (printed == 5) {
                break;

            }
        }

        //happy coding

    }



    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}