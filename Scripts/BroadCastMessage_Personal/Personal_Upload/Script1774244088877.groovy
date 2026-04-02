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

WebUI.callTestCase(findTestCase('BroadCastMessage_Personal/BroadCast_MessagePersonal'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCastMessage_Personal/div_upload                                 Upload'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCastMessage_Personal/div_download                               _7f796f'))

WebUI.uploadFile(findTestObject('Object Repository/Admin_Portal/BroadCastMessage_Personal/input_Upload_file'), 'C:\\\\Users\\\\Admin\\\\Downloads\\\\userList_C.csv')

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/BroadCastMessage_Personal/p_Note Only .csv and .xlsx files are allowed'), 
    5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCastMessage_Personal/div_upload                                 _91b902'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/BroadCastMessage_Personal/input_text'), 'Test 01')

WebUI.setText(findTestObject('Object Repository/Admin_Portal/BroadCastMessage_Personal/textarea'), 'checking notification!!')

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCastMessage_Personal/i_keyboard_arrow_down'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCastMessage_Personal/i_keyboard_arrow_down'))

WebUI.click(findTestObject('Admin_Portal/BroadCastMessage_Personal/div_Send Message'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCastMessage_Personal/div_okay'))

