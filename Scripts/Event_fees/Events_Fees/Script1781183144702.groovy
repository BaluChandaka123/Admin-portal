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
import java.util.Random as Random
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import java.util.Random

WebUI.callTestCase(findTestCase('Admin_Page/Admin_page'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Event_Fees/div_Events Fee'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Event_Fees/h5_Events Fee Limit Configuration'), 
    1)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Event_Fees/i_edit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text'), '10r')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_1'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_1'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_1'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_1'), '11')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_2'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_2'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_2'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_2'), '111')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_3'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_3'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_3'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_3'), '120')

WebUI.click(findTestObject('Object Repository/Admin_Portal/Event_Fees/div_Submit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Event_Fees/div_okay'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Event_Fees/i_edit_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Event_Fees/div_Submit'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Event_Fees/button_okay'))

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import java.util.Random

File file = new File("C:\\Users\\Admin\\Documents\\Admin_Portal\\Event_fees\\Event start and end file.ods")
int lastNumber = file.exists() ? Integer.parseInt(file.text.trim()) : 0

// User-provided start number
int startNumber = 141
int endNumber = startNumber + 9

// Validation: must be greater than last used
if (startNumber <= lastNumber) {
    throw new IllegalStateException("Start number " + startNumber + " has already been used or is too low. Last used was " + lastNumber)
}

// Actions
WebUI.click(findTestObject('Object Repository/Admin_Portal/Event_Fees/div_Add'))
WebUI.setText(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text'), 'sanity check')
WebUI.setText(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_1'), getRandomPrice())
WebUI.setText(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_2'), startNumber.toString())
WebUI.setText(findTestObject('Object Repository/Admin_Portal/Event_Fees/input_text_3'), endNumber.toString())
WebUI.click(findTestObject('Object Repository/Admin_Portal/Event_Fees/div_Submit'), FailureHandling.STOP_ON_FAILURE)
WebUI.click(findTestObject('Admin_Portal/Event_Fees/div_okay_1'))

// Save next expected start number
file.text = (startNumber).toString()

String getRandomPrice() {
    List<String> suffixes = ['.86', '.95', '.105']
    Random rand = new Random()
    int base = 100 + rand.nextInt(50)
    return base.toString() + suffixes.get(rand.nextInt(suffixes.size()))
}

