import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomeInternetService {

    private final By phoneInternetField = By.xpath("//input[@id='internet-phone']");
    private final By amountInternetField = By.xpath("//input[@id='internet-sum']");
    private final By emailInternetField = By.xpath("//input[@id='internet-email']");
    private final By listOfServices = By.xpath("//button[@class='select__header']");
    private final By homeInternet = By.xpath("//p[contains(text(),'Домашний интернет')]");

    private final WebDriver driver;

    public HomeInternetService(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Получение текста плейсхолдера поля телефон")
    public String getPlaceholderPhoneFieldHomeInternetServices() {
        WebElement input = driver.findElement(phoneInternetField);
        return input.getAttribute("placeholder");
    }

    @Step("Получение текста плейсхолдера поля сумма")
    public String getPlaceholderAmountFieldHomeInternetServices() {
        WebElement input = driver.findElement(amountInternetField);
        return input.getAttribute("placeholder");
    }

    @Step("Получение текста плейсхолдера поля email")
    public String getPlaceholderEmailFieldHomeInternetServices() {
        WebElement input = driver.findElement(emailInternetField);
        return input.getAttribute("placeholder");
    }
    @Step("Выбор услуги 'Домашний интернет' из списка услуг")
    public HomeInternetService choosingHomeInternetService() {
        driver.findElement(listOfServices).click();
        driver.findElement(homeInternet).click();
        return this;
    }
}
