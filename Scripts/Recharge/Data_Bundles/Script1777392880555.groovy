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

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/i_keyboard_arrow_down'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/div_Data Bundles'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/h5_Recharge Data Bundle Details'), 
    1)

WebUI.takeScreenshot('C:\\Users\\Admin\\Documents\\Admin_Portal\\Recharge\\data_bundles\\dataBundles.png')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/i_edit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text'), Keys.chord(Keys.CONTROL, 
        'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Admin_Portal/Recharge/Databundles/input_text'), '2')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_1'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_1'), Keys.chord(Keys.CONTROL, 
        'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_1'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_1'), '2')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_2'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_2'), Keys.chord(Keys.CONTROL, 
        'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_2'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_2'), 'free top-up')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_3'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_3'), Keys.chord(Keys.CONTROL, 
        'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_3'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_3'), '39')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_4'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_4'), Keys.chord(Keys.CONTROL, 
        'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_4'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_4'), 'testing')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/div_Submit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/div_okay'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/div_Add'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text'), '2.4')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/div_Data'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_5'), '3')

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_1'), 'testing sanity')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/div_Validity'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_2'), '22')

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/input_text_3'), 'Unlimited calls')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/div_Submit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Recharge/Databundles/div_okay_1'))

