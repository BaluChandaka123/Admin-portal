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
import org.openqa.selenium.WebDriver as WebDriver
import org.openqa.selenium.WebElement as WebElement
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor
import org.openqa.selenium.interactions.Actions as Actions

WebUI.click(findTestObject('Object Repository/Admin_Portal/a_MARKET PLACE'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Admin_Portal/Search/Search_VendorMarketplace/a_Configuration'), 10, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_Marketplace Wallet                     _b939e6'), 
    10, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Search/Search_VendorMarketplace/i_edit'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Search/Search_VendorMarketplace/div_BULK PAYMENT'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Search/Search_VendorMarketplace/div_BULK PAYMENT_01'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Search/Search_VendorMarketplace/div_SUBMIT'), FailureHandling.CONTINUE_ON_FAILURE)

// Call the reusable keyword
CustomKeywords.'helpers.ToggleHelper.clickAllToggles'()

WebUI.scrollToElement(findTestObject('Object Repository/Admin_Portal/a_Preview'), 5, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/a_Preview'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/a_Configuration_1'), FailureHandling.CONTINUE_ON_FAILURE)

