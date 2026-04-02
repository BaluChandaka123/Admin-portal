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

WebUI.callTestCase(findTestCase('Banners/Banners'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_New'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_Campaign Name'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/input_IMAGE_campaign_name'), 'Balu')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/input_IMAGE_from_date'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_29'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/input_IMAGE_to_date'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_31'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/input_IMAGE_campaign_name_1'), '1')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_NEXT'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_Normal URL'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_Normal URL'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/input_Generate Deeplink_normal_url'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_Generate Deeplink'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_Generate Deeplink'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/i_arrow_drop_down'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_Bill Payment'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/i_arrow_drop_down_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_balu'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/i_arrow_drop_down_2'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_balu_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_NEXT_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_PREVIOUS'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_PREVIOUS_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_NEXT'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_SKIP'))

WebUI.uploadFile(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/input_text'), 'C:\\\\Users\\\\Admin\\\\Downloads\\\\Diksha_Banners_upload.jpg')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_SUBMIT_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/div_okay'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Banners/Banners_New/a_List'))

