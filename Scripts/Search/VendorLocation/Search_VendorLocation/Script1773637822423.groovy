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

WebUI.callTestCase(findTestCase('Search/01Search_page'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/i_arrow_drop_down'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Admin_Portal/div_Vendor Location'), 10)

WebUI.verifyElementText(findTestObject('Object Repository/Admin_Portal/div_Vendor Location'), 'Vendor Location')

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Vendor Location'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/input_text'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/input_text_1'), '29750')

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_Search'), 20)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Search'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_Reference'), 20)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_Vendor'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_Location Name'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_Action'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/td_29750'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/td_Partner Vendor Parent ( 2975 )'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/td_Partner Vendor'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/i_arrow_right_alt'))

