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

WebUI.callTestCase(findTestCase('Admin_Page/Admin_page'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Bank_Info/div_Bank Info'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Bank_Info/h5_List of All Banks'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Bank_Info/th_Bank Namearrow_upward'), FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Bank_Info/th_Bank Namearrow_upward'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Bank_Info/th_Action'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Bank_Info/i_visibility'))

WebUI.takeScreenshot('C:\\Users\\Admin\\Documents\\Admin_Portal\\Bank_Info\\Bank_Details.png')

WebUI.scrollToPosition(0, 9999)

WebUI.takeScreenshot('C:\\Users\\Admin\\Documents\\Admin_Portal\\Bank_Info\\Bank_Details.png')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Bank_Info/a_List of All Banks'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Bank_Info/i_edit'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Bank_Info/h5_Edit Bank Info'), 5)

WebUI.scrollToElement(findTestObject('Object Repository/Admin_Portal/Bank_Info/div_Submit'), 0)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Bank_Info/div_Submit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Bank_Info/div_okay'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Bank_Info/a_List of All Banks'))

