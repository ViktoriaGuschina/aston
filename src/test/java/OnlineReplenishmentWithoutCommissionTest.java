import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.concurrent.TimeUnit;

public class OnlineReplenishmentWithoutCommissionTest {

    String title = "//div[@class='col-12 col-xl-8']//h2[1]";
    String logoVisa = "//img[@alt='Visa']";
    String masterCard = "//img[@alt='MasterCard']";
    String verifiedByVisa = "//img[@alt='Verified By Visa']";
    String masterCardSecureCode = "//img[@alt='Verified By Visa']";
    String belcart = "//img[@alt='Белкарт']";
    String learnMoreAboutServiceButton = "//a[contains(text(),'Подробнее о сервисе')]";
    String titlePaymentByBankCard = "//h3[contains(text(),'Оплата банковской картой')]";
    String phoneField = "//input[@id='connection-phone']";
    String amountField = "//input[@id='connection-sum']";
    String emailField = "//input[@id='connection-email']";
    String continueButton = "//button[contains(text(), 'Продолжить')]";

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.mts.by/");
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.findElement(By.id("cookie-agree")).click();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Disabled
    @Test
    public void titleTest() {
        WebElement block = driver.findElement(By.xpath(title));
        String title = block.getText();
        Assertions.assertTrue(title.contains("ОНЛАЙН ПОПОЛНЕНИЕ\n" +
                "БЕЗ КОМИССИИ"));
    }

    @Disabled
    @Test
    public void logoVisibleTest() {
        try {
            WebElement visaLogo = driver.findElement(By.xpath(logoVisa));
            Assertions.assertTrue(visaLogo.isDisplayed(), "Логотип Visa не отображается");

            WebElement verifiedByVisaLogo = driver.findElement(By.xpath(verifiedByVisa));
            Assertions.assertTrue(verifiedByVisaLogo.isDisplayed(), "Логотип Verified By Visa не отображается");

            WebElement mastercardLogo = driver.findElement(By.xpath(masterCard));
            Assertions.assertTrue(mastercardLogo.isDisplayed(), "Логотип Mastercard не отображается");

            WebElement masterCardSecureCodeLogo = driver.findElement(By.xpath(masterCardSecureCode));
            Assertions.assertTrue(masterCardSecureCodeLogo.isDisplayed(), "Логотип Master Card Secure Code не отображается");

            WebElement belcartLogo = driver.findElement(By.xpath(belcart));
            Assertions.assertTrue(belcartLogo.isDisplayed(), "Логотип Белкарт не отображается");
        } catch (Exception e) {
            System.out.println("Логотипы не видны");
        }
    }

    @Disabled
    @Test
    public void clickOnLinkToLearnMoreAboutServiceTest() {
        driver.findElement(By.xpath(learnMoreAboutServiceButton)).click();
        WebElement title = driver.findElement(By.xpath(titlePaymentByBankCard));
        String titleText = title.getText();
        Assertions.assertTrue(titleText.contains("Оплата банковской картой"));
    }

    @Test
    public void fillingOutFormTest() throws InterruptedException {
        driver.findElement(By.xpath(phoneField)).click();
        driver.findElement(By.xpath(phoneField)).sendKeys("297777777");
        driver.findElement(By.xpath(amountField)).click();
        driver.findElement(By.xpath(amountField)).sendKeys("100");
        driver.findElement(By.xpath(emailField)).click();
        driver.findElement(By.xpath(emailField)).sendKeys("test@yandex.ru");
        driver.findElement(By.xpath(continueButton)).click();
        ScreenshotUtils.takeScreenshot(driver);
    }

}
