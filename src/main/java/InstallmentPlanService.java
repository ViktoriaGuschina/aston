import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class InstallmentPlanService {
    private final By phoneField = By.xpath("//input[@id='score-instalment']");
    private final By amountField = By.xpath("//input[@id='instalment-sum']");
    private final By emailField = By.xpath("//input[@id='internet-email']");
    private final By listOfServices = By.xpath("//button[@class='select__header']");
    private final By installmentPlan = By.xpath("//p[contains(text(),'Рассрочка')]");

    private final WebDriver driver;

    public InstallmentPlanService(WebDriver driver) {
        this.driver = driver;
    }
    @Step("Получение текста плейсхолдера поля телефон")
    public String getPlaceholderPhoneFieldInstallmentPlanServices() {
        WebElement input = driver.findElement(phoneField);
        return input.getAttribute("placeholder");
    }

    @Step("Получение текста плейсхолдера поля сумма")
    public String getPlaceholderAmountFieldInstallmentPlanServices() {
        WebElement input = driver.findElement(amountField);
        return input.getAttribute("placeholder");
    }

    @Step("Получение текста плейсхолдера поля email")
    public String getPlaceholderEmailFieldInstallmentPlanServices() {
        WebElement input = driver.findElement(emailField);
        return input.getAttribute("placeholder");
    }

    @Step("Выбор услуги 'Рассрочка' из списка услуг")
    public InstallmentPlanService choosingInstallmentPlanService() {
        driver.findElement(listOfServices).click();
        driver.findElement(installmentPlan).click();
        return this;
    }
}
