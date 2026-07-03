import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import org.openqa.selenium.By as By
import org.openqa.selenium.WebElement as WebElement

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/a_BANK'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/a_BANK'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/body_okay   okayPlease stand by  DisableEna_e66a5b'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/b_Aruba Bank'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Search/Bank/p_Bank Account Number 2512000190'), 
    10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/body_okay   okay        Please stand by Dis_5d51bf'))

List<WebElement> timeSlotRows = DriverFactory.getWebDriver().findElements(By.xpath('//div[contains(@class,\'v-input--checkbox\')]'))

int index = 1

for (WebElement row : timeSlotRows) {
    String label = row.getText()

    println((('Testing time slot #' + index) + ' → ') + label)

    // Find the input element inside the row
    WebElement checkbox = row.findElement(By.xpath('.//input[@type=\'checkbox\']'))

    // Use JavaScript click to avoid interception
        ((DriverFactory.getWebDriver()) as org.openqa.selenium.JavascriptExecutor).executeScript('arguments[0].click();', 
        checkbox)

    WebUI.delay(1)

        ((DriverFactory.getWebDriver()) as org.openqa.selenium.JavascriptExecutor).executeScript('arguments[0].click();', 
        checkbox)

    WebUI.delay(1)

    index++
}

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_SAVE'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_SAVE'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_SAVE_1'))

WebUI.click(findTestObject('Admin_Portal/Search/Bank/Bank_okay'))

WebUI.verifyElementPresent(findTestObject('Admin_Portal/a_CONTACT'), 10)

WebUI.click(findTestObject('Admin_Portal/a_CONTACT'))

WebUI.verifyElementPresent(findTestObject('Admin_Portal/h5_Contact'), 10)

WebUI.verifyElementPresent(findTestObject('Admin_Portal/div_Address  Airport Queen Beatrix Internat_0b7746'), 20)

WebUI.click(findTestObject('Admin_Portal/div_EDIT'))

WebUI.verifyElementPresent(findTestObject('Admin_Portal/h5_Edit Contact'), 10)

WebUI.scrollToElement(findTestObject('Admin_Portal/Search/VendorUptoContacts/div_UPDATE'), 10)

WebUI.verifyElementPresent(findTestObject('Admin_Portal/Search/VendorUptoContacts/div_UPDATE'), 10)

WebUI.click(findTestObject('Admin_Portal/Search/VendorUptoContacts/div_UPDATE'))

WebUI.click(findTestObject('Admin_Portal/Search/VendorUptoContacts/div_okay'))

