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

WebUI.scrollToElement(findTestObject('Object Repository/Admin_Portal/a_EMPLOYEES'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/a_EMPLOYEES'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/h5_Employees'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_Status'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_arrow_upwardReference'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_arrow_upwardFirst Name'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_arrow_upwardLast Name'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_arrow_upwardRoles'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_QR Code'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_Actions'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Actions_v-input--selection-controls__ri_27b7f0'), FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Actions_v-input--selection-controls__ri_27b7f0'), FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/td_2975001'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/td_Partner Vendor_1'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/td_Owner'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/td_owner (1)'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/i_crop_original'))

WebUI.scrollToElement(findTestObject('Object Repository/Admin_Portal/div_Download'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Download'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_close'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/i_arrow_right_alt_1'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_Edit Employees'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_First Name'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_Last Name'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_manager'), FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_manager_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_UPDATE'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_okay'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/a_Employees (1)'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_owner_v-input--selection-controls__ripp_663ba2'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_owner_v-input--selection-controls__ripp_663ba2'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/td_2975002_1'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/td_Partner Vendor_2'), 10)

WebUI.verifyElementPresent(findTestObject('Admin_Portal/td_Manager'), 10)

WebUI.verifyElementPresent(findTestObject('Admin_Portal/td_manager (1)'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/i_crop_original_1'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/p_2975002'), 10)

WebUI.scrollToElement(findTestObject('Object Repository/Admin_Portal/div_Download'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Download'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_close'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/i_arrow_right_alt_2'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_manager'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_manager_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_UPDATE'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_okay'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/input_Edit Employees_Last'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Last Name'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_owner'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_owner_1'))

