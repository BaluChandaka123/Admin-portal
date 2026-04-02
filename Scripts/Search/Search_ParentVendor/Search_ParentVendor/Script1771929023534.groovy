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

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Parent Vendor'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/input_text'), '2795')

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Search'))

WebUI.waitForElementVisible(findTestObject('Admin_Portal/td_2795'), 10)

WebUI.verifyElementText(findTestObject('Object Repository/Admin_Portal/td_2795'), '2795')

WebUI.waitForElementVisible(findTestObject('Admin_Portal/td_Diksha Parking'), 10)

WebUI.verifyElementText(findTestObject('Object Repository/Admin_Portal/td_Diksha Parking'), 'Diksha Parking')

WebUI.click(findTestObject('Object Repository/Admin_Portal/i_arrow_right_alt'))

WebUI.navigateToUrl('https://stg-admin.pay.aw/search/vendor/details?queryString=2795')

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Details_v-input--selection-controls__ri_b5a048'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Details_v-input--selection-controls__ri_b5a048'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_EDIT'))

WebUI.waitForElementVisible(findTestObject('Admin_Portal/input_Edit Details_Business_name'), 10)

WebUI.verifyElementText(findTestObject('Object Repository/Admin_Portal/input_Edit Details_Business_name'), '')

WebUI.waitForElementVisible(findTestObject('Admin_Portal/div_Bill Payments'), 10)

WebUI.verifyElementText(findTestObject('Object Repository/Admin_Portal/div_Bill Payments'), 'Bill Payments')

WebUI.waitForElementVisible(findTestObject('Admin_Portal/textarea_Bill Payments_item_description'), 10)

WebUI.verifyElementText(findTestObject('Object Repository/Admin_Portal/textarea_Bill Payments_item_description'), '')

WebUI.waitForElementVisible(findTestObject('Admin_Portal/textarea_Bill Payments_item_description_1'), 10)

WebUI.verifyElementText(findTestObject('Object Repository/Admin_Portal/textarea_Bill Payments_item_description_1'), '')

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_UPDATE'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_okay'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/a_LOCATIONS'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Action_v-input--selection-controls__rip_c74123'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Action_v-input--selection-controls__rip_c74123'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/a_LOGO'))

