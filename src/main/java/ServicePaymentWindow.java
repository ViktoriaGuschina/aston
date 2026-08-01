import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ServicePaymentWindow {

    private final By iFrame = By.xpath("//iframe[contains(@src, 'checkout.bepaid.by/widget_v2')]");
    private final By googlePayButton = By.xpath("//button[@id='gpay-button-online-api-id']");
    public static final By cost = By.xpath("//div[@class='pay-description__cost']//span[@class='ng-star-inserted']");
    private final By buttonPay = By.xpath("//button[contains(@class, 'colored disabled')]//span");
    private final By phoneLine = By.xpath("//span[contains(text(), '375297777777')]");

//    private final By numberCardField = By.xpath("//input[@formcontrolname='creditCard']");
//    private final By validityPeriodField = By.xpath("//input[@formcontrolname='expirationDate']");
//    private final By cvcField = By.xpath("//input[@formcontrolname='cvc']");
//    private final By nameField = By.xpath("//input[@formcontrolname='holder']");

    private final By numberCardLabel = By.xpath("//label[contains(text(),'Номер карты')]");
    private final By validityPeriodLabel = By.xpath("//label[contains(text(),'Срок действия')]");
    private final By cvcLabel = By.xpath("//label[contains(text(),'CVC')]");
    private final By nameLabel = By.xpath("//label[contains(text(),'Имя и фамилия')]");

    private final By cardLogosContainer = By.xpath("//div[@class='cards-brands__container']");
    private final By visaLogo = By.xpath("//img[@src='assets/images/payment-icons/card-types/visa-system.svg']");
    private final By mastercardLogo = By.xpath("//img[@src='assets/images/payment-icons/card-types/mastercard-system.svg']");
    private final By belkartLogo = By.xpath("//img[@src='assets/images/payment-icons/card-types/belkart-system.svg']");
    private final By maestroLogo = By.xpath("//img[@src='assets/images/payment-icons/card-types/maestro-system.svg']");
    private final By mirLogo = By.xpath("//img[@src='assets/images/payment-icons/card-types/mir-system-ru.svg']");

    private final WebDriver driver;

    public ServicePaymentWindow(WebDriver driver) {
        this.driver = driver;
    }

    public ServicePaymentWindow switchingToPaymentIframe() {
        WebElement iframe = driver.findElement(iFrame);
        driver.switchTo().frame(iframe);
        return this;
    }

    public ServicePaymentWindow googlePayButtonIsDisable() {
        driver.findElement(googlePayButton).click();
        return this;
    }

    public ServicePaymentWindow exitingIframe() {
        driver.switchTo().defaultContent();
        return this;
    }

    public String getTextCost() {
        WebElement text = driver.findElement(cost);
        return text.getText().trim();
    }

    public String getTextButtonPay() {
        WebElement span = driver.findElement(buttonPay);
        return span.getText().trim();
    }

    public String getTextPhoneLine() {
        WebElement span = driver.findElement(phoneLine);
        return span.getText().trim();
    }

    public String getPlaceholderNumberCardField() {
        WebElement label = driver.findElement(numberCardLabel);
        return getTextFromLabel(label);
    }

    public String getPlaceholderValidityPeriodField() {
        WebElement label = driver.findElement(validityPeriodLabel);
        return getTextFromLabel(label);
    }

    public String getPlaceholderCvcField() {
        WebElement label = driver.findElement(cvcLabel);
        return getTextFromLabel(label);
    }

    public String getPlaceholderNameField() {
        WebElement label = driver.findElement(nameLabel);
        return getTextFromLabel(label);
    }

    private String getTextFromLabel(WebElement label) {
        String text = label.getText();

        if (text == null || text.isEmpty()) {
            text = label.getAttribute("textContent");
        }

        if (text == null || text.isEmpty()) {
            text = label.getAttribute("innerHTML");
        }

        if (text == null || text.isEmpty()) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            text = (String) js.executeScript("return arguments[0].textContent.trim();", label);
        }

        return text != null ? text.trim() : "";
    }

    public boolean areAllCardLogosVisible() {
        try {
            boolean visaVisible = isElementVisible(visaLogo);
            boolean mastercardVisible = isElementVisible(mastercardLogo);
            boolean belkartVisible = isElementVisible(belkartLogo);

            boolean maestroVisible = isElementVisible(maestroLogo);
            boolean mirVisible = isElementVisible(mirLogo);
            boolean atLeastOneAnimatedVisible = maestroVisible || mirVisible;

            return visaVisible && mastercardVisible && belkartVisible && atLeastOneAnimatedVisible;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isElementVisible(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
