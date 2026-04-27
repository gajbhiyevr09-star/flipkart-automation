package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    WebDriver driver;

    WebDriverWait wait;

    public Wrappers(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    // open URL
    public void openURL(String url) {
        driver.get(url);
    }

    // CLICK
    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();

    }

    // ENTER
    public void pressEnter(By locator) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(Keys.ENTER);

    }

    // ENTER TEXT
    public void enterText(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    // GET ELEMENTS

    public List<WebElement> getElements(By locator) {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    // Check if ELEMENTS PRESENT

    public boolean isElementPresent(By locator) {

        try {
            driver.findElement(locator);

            return true;

        } catch (Exception e) {

            return false;

        }
    }

    // SLEEP
    public void sleep(int ms) {

        try {

            Thread.sleep(ms);

        } catch (InterruptedException e) {

            e.printStackTrace();
        }
    }

    // CLOSE POP_UP

    public void closePopUp(By locator) {

        if (isElementPresent(locator)) {
            click(locator);
        }
    }

}
