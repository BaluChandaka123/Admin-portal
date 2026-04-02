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

WebUI.callTestCase(findTestCase('Search/VendorLocation/Search_VendorLocation'), [:], FailureHandling.CONTINUE_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/a_Voice Call Notification'), 10, 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/a_Voice Call Notification'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/h5_Voice Call Notification'), 5, 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/div_Voice Call Notification_v-input--select_2e9039'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/div_okay'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/label_Enable Voice Call Notification in Vendor App'), 
    5, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/div_Voice Call Notification_v-input--select_a8293f'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/div_okay'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/div_Voice Call Notification_v-input--select_a8293f'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/VendorTime/Vendor_Time/div_okay'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/label_Enable Voice Call Notification Orders'), 
    5, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/div_Voice Call Notification_v-input--select_a8293f_1'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/div_okay'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/div_Voice Call Notification_v-input--select_a8293f_1'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/div_okay'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/label_Enable Voice Call Notification Payments'), 
    5, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/Vendor_Voice_call_notififcation/div_Voice Call Notification_v-input--select_2e9039'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/VendorTime/Vendor_Time/div_okay'), FailureHandling.CONTINUE_ON_FAILURE)

