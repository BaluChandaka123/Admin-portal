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

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/i_keyboard_arrow_down'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/div_Prepaid'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/h5_Recharge Prepaid Details'), 
    1)

WebUI.takeScreenshot('C:\\Users\\Admin\\Documents\\Admin_Portal\\Recharge\\prepaid\\Prepaid_Plans.png')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/i_edit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text'), '65')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text_1'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text_1'), Keys.chord(Keys.CONTROL, 
        'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text_1'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text_1'), '120')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text_2'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text_2'), Keys.chord(Keys.CONTROL, 
        'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text_2'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text_2'), 'Calls Afl. 65.00')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/div_update'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/div_okay'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/div_Add'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text'), '15.5')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/div_Validity'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text_3'), '29')

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/input_text_1'), 'Unlimited calls, data')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/div_Submit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Prepaid/div_okay_1'))

