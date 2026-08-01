import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class СommunicationService {

    private final By title = By.xpath("//div[@class='col-12 col-xl-8']//h2[1]");

    private final By logoVisa = By.xpath("//img[@alt='Visa']");
    private final By masterCard = By.xpath("//img[@alt='MasterCard']");
    private final By verifiedByVisa = By.xpath("//img[@alt='Verified By Visa']");
    private final By masterCardSecureCode = By.xpath("//img[@alt='MasterCard Secure Code']");
    private final By belcart = By.xpath("//img[@alt='Белкарт']");

    private final By learnMoreAboutServiceButton = By.xpath("//a[contains(text(),'Подробнее о сервисе')]");
    private final By titlePaymentByBankCard = By.xpath("//h3[contains(text(),'Оплата банковской картой')]");
    private final By phoneField = By.xpath("//input[@id='connection-phone']");
    private final By amountField = By.xpath("//input[@id='connection-sum']");
    private final By emailField = By.xpath("//input[@id='connection-email']");
    private final By continueButton = By.xpath("//button[contains(text(), 'Продолжить')]");


    private final WebDriver driver;

    public СommunicationService(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        WebElement block = driver.findElement(title);
        return block.getText();
    }

    public boolean isVisaLogoDisplayed() {
        return driver.findElement(logoVisa).isDisplayed();
    }

    public boolean isVerifiedByVisaDisplayed() {
        return driver.findElement(verifiedByVisa).isDisplayed();
    }

    public boolean isMasterCardDisplayed() {
        return driver.findElement(masterCard).isDisplayed();
    }

    public boolean isMasterCardSecureCodeDisplayed() {
        return driver.findElement(masterCardSecureCode).isDisplayed();
    }

    public boolean isBelcartDisplayed() {
        return driver.findElement(belcart).isDisplayed();
    }

    public СommunicationService clickLearnMoreAboutServiceButton() {
        driver.findElement(learnMoreAboutServiceButton).click();
        return this;
    }

    public String getTitlePaymentByBankCard() {
        WebElement title = driver.findElement(titlePaymentByBankCard);
        return title.getText();
    }

    private СommunicationService clickPhoneField() {
        driver.findElement(phoneField).click();
        return this;
    }

    private СommunicationService typePhoneField(String phone) {
        driver.findElement(phoneField).sendKeys(phone);
        return this;
    }

    private СommunicationService clickAmountField() {
        driver.findElement(amountField).click();
        return this;
    }

    private СommunicationService typeAmountField(String amount) {
        driver.findElement(amountField).sendKeys(amount);
        return this;
    }

    private СommunicationService clickEmailField() {
        driver.findElement(emailField).click();
        return this;
    }

    private СommunicationService typeEmailField(String email) {
        driver.findElement(emailField).sendKeys(email);
        return this;
    }

    private СommunicationService clickContinueButton() {
        driver.findElement(continueButton).click();
        return this;
    }

    public СommunicationService fillingOutFormCommunicationServices(String phone, String amount, String email) {
        clickPhoneField();
        typePhoneField(phone);
        clickAmountField();
        typeAmountField(amount);
        clickEmailField();
        typeEmailField(email);
        clickContinueButton();
        return this;
    }


    public String getPlaceholderPhoneFieldСommunicationServices() {
        WebElement input = driver.findElement(phoneField);
        return input.getAttribute("placeholder");
    }

    public String getPlaceholderAmountFieldСommunicationServices() {
        WebElement input = driver.findElement(amountField);
        return input.getAttribute("placeholder");
    }

    public String getPlaceholderEmailFieldСommunicationServices() {
        WebElement input = driver.findElement(emailField);
        return input.getAttribute("placeholder");
    }
}
