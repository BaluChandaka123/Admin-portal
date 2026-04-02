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

WebUI.callTestCase(findTestCase('Admin_Page/Admin_page'), [:], FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Register/div_Register'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Register/i_arrow_drop_down'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Register/div_Parent Vendor'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Register/input_text'), '2975', FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Register/div_Search'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Register/td_Partner Vendor Parent'), 10, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Register/i_arrow_drop_down'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Register/div_Vendor Location'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Register/input_text'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Admin_Portal/Register/input_text'), Keys.chord(Keys.CONTROL, 'a'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Admin_Portal/Register/input_text'), Keys.chord(Keys.BACK_SPACE), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Register/input_text'), '29750', FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Register/div_Search'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Register/td_Partner Vendor'), 10, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Register/i_arrow_drop_down'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Register/div_Location Employees'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Register/input_text'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Admin_Portal/Register/input_text'), Keys.chord(Keys.CONTROL, 'a'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Admin_Portal/Register/input_text'), Keys.chord(Keys.BACK_SPACE), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Register/input_text'), '2975001', FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Register/div_Search'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Register/td_Partner Vendor Owner'), 5, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Register/td_manager'), 5, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Register/input_text'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Admin_Portal/Register/input_text'), Keys.chord(Keys.CONTROL, 'a'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Admin_Portal/Register/input_text'), Keys.chord(Keys.BACK_SPACE), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Register/input_text'), '2975002', FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Register/div_Search'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Register/td_Partner Vendor Manager'), 5, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Register/td_manager'), 5, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Register/i_arrow_drop_down'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Register/div_Marketplace Wallet'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Register/input_text'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Admin_Portal/Register/input_text'), Keys.chord(Keys.CONTROL, 'a'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Admin_Portal/Register/input_text'), Keys.chord(Keys.BACK_SPACE), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Register/input_text'), '2975005', FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Register/div_Search'), FailureHandling.CONTINUE_ON_FAILURE)

