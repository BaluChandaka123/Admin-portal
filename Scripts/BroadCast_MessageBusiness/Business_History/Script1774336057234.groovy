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

WebUI.callTestCase(findTestCase('BroadCast_MessageBusiness/BroadCast_MessageBusiness'), [:], FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/business_History/div_history                                _373cf4'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.scrollToPosition(0, 9999, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.scrollToPosition(0, 0, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/business_History/div_Filter'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/business_History/input_text'), 'Test message', 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/BroadCast_MessageBusiness/business_History/div_Filter'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/business_History/input_text'), Keys.chord(
        Keys.CONTROL, 'a'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Admin_Portal/BroadCast_MessageBusiness/business_History/input_text'), Keys.chord(Keys.BACK_SPACE), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/business_History/input_text'), 'T2', 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/business_History/div_download                               _0e439f'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/BroadCast_MessageBusiness/business_History/div_okay'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/business_History/i_visibility'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/business_History/div_Download Users List'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/business_History/div_Close'), FailureHandling.CONTINUE_ON_FAILURE)

