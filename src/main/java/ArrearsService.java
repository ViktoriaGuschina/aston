import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ArrearsService {

    private final By accountNumberField = By.xpath("//input[@id='score-arrears']");
    private final By amountField = By.xpath("//input[@id='arrears-sum']");
    private final By emailField = By.xpath("//input[@id='arrears-email']");
    private final By listOfServices = By.xpath("//button[@class='select__header']");
    private final By arrears = By.xpath("//p[contains(text(),'Задолженность')]");

    private final WebDriver driver;

    public ArrearsService(WebDriver driver) {
        this.driver = driver;
    }

    public String getPlaceholderAccountNumberFieldArrearsServices() {
        WebElement input = driver.findElement(accountNumberField);
        return input.getAttribute("placeholder");
    }

    public String getPlaceholderAmountFieldArrearsServices() {
        WebElement input = driver.findElement(amountField);
        return input.getAttribute("placeholder");
    }

    public String getPlaceholderEmailFieldArrearsServices() {
        WebElement input = driver.findElement(emailField);
        return input.getAttribute("placeholder");
    }

    public ArrearsService choosingArrearsService() {
        driver.findElement(listOfServices).click();
        driver.findElement(arrears).click();
        return this;
    }
}
