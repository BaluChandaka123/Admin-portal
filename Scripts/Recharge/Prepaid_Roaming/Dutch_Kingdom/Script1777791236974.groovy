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

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/i_keyboard_arrow_down'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/div_Prepaid Roaming'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/div_Dutch Kingdom'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/h5_Dutch Kingdom Roaming Details'), 
    1)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/i_edit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text'), Keys.chord(
        Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text'), Keys.chord(
        Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text'), '0.5')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_1'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_1'), Keys.chord(
        Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_1'), Keys.chord(
        Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_1'), '500')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_2'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_2'), Keys.chord(
        Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_2'), Keys.chord(
        Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_2'), 'ROAM_PREPAID_DUTCH01')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_3'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_3'), Keys.chord(
        Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_3'), Keys.chord(
        Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_3'), '1')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_4'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_4'), Keys.chord(
        Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_4'), Keys.chord(
        Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_4'), '500 MB, 1 Day, 30 min OG, 10 SMS, Free IC')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/div_Submit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/div_okay'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/div_Add'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text'), '4.7')

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_5'), '25')

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_1'), 'Unlimted data for 3days')

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_2'), '3')

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/input_text_3'), 'calls and data unlimited for 3 days')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/div_Submit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid_Roaming/Dutch_Kingdom/div_okay_1'))

