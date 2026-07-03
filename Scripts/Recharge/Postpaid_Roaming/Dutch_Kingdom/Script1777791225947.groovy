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

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/i_keyboard_arrow_down'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/div_Postpaid Roaming'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/div_Dutch Kingdom'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/h5_Dutch Kingdom Roaming Details'), 
    2)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/i_edit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text'), Keys.chord(
        Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text'), Keys.chord(
        Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text'), '0.5')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_1'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_1'), Keys.chord(
        Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_1'), Keys.chord(
        Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_1'), '2')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_2'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_2'), Keys.chord(
        Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_2'), Keys.chord(
        Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_2'), 'MB2')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_3'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_3'), Keys.chord(
        Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_3'), Keys.chord(
        Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_3'), '2')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_4'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_4'), Keys.chord(
        Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_4'), Keys.chord(
        Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_4'), '2 GB, 2Days')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/div_Submit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/div_okay'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/div_Add'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text'), '71')

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_5'), '4')

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_1'), 'Pre-limited offer')

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_2'), '200')

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/input_text_3'), 'pre-limited offer for employees')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/div_Submit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Postpaid_Roaming/Dutch_Kingdom/div_okay_1'))

