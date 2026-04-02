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

WebUI.callTestCase(findTestCase('Search/VendorLocation/Search_VendorLocation'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/a_MARKET PLACE'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/a_Configuration'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_Marketplace Wallet                     _b939e6'), 
    0)

WebUI.click(findTestObject('Object Repository/Admin_Portal/i_edit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_BULK PAYMENT'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_BULK PAYMENT_1'))

WebUI.click(findTestObject('Admin_Portal/VendorMarket place/div_SUBMIT'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/b_Catalogue Type                           _98bc21'), 
    10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Catalogue Type                         _c38ae5'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Catalogue Type                         _1f115e'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/label_Catalogue Access for Vendor_1'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Catalogue Type                         _c38ae5_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Catalogue Type                         _c38ae5_1'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/label_Catalogue in App'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Catalogue Type                         _c38ae5_2'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Catalogue Type                         _c38ae5_2'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/label_Enable Payment Request'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Catalogue Type                         _1f115e_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Catalogue Type                         _1f115e_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Catalogue Type                         _1f115e_2'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/label_Enable Fuel'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/label_Food Voucher'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Catalogue Type                         _1f115e_2'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Catalogue Type                         _1f115e_3'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Catalogue Type                         _1f115e_3'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/label_Enable Web Payment'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Catalogue Type                         _1f115e_4'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Catalogue Type                         _1f115e_4'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/label_Eadjustments'), 10)

WebUI.scrollToElement(findTestObject('Object Repository/Admin_Portal/a_Preview'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/a_Preview'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/a_Configuration_1'))

