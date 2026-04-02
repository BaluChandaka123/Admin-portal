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

WebUI.callTestCase(findTestCase('News_Center/News_Center'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/div_HISTORY_v-input--selection-controls__ripple (1)'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/i_arrow_drop_down'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/div_60 Days'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/i_arrow_drop_down'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/div_30 Days'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/i_arrow_drop_down'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/div_7 Days'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/i_arrow_drop_down'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/div_1 Day'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/div_HISTORY_v-input--selection-controls__ripple_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/i_arrow_drop_down_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/a_Maintenance'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/i_arrow_drop_down_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/a_Pin'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/i_arrow_drop_down_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/a_Save'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/i_arrow_drop_down_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/a_Pinless'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/i_arrow_drop_down_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/a_Biometric'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/i_arrow_drop_down_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/a_Settings'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/i_arrow_drop_down_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/a_Profile'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/i_arrow_drop_down_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/a_Release Notes'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/i_arrow_drop_down_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/a_General'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/i_arrow_drop_down_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/a_News'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/input_News_Title'), 'Test 01')

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/div_News_text1'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/div_News_text1'), 'Hi guys!! Checking news notification')

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/div_SEND MESSAGE'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_Vendors/div_okay'))

WebUI.scrollToPosition(0, 0)

