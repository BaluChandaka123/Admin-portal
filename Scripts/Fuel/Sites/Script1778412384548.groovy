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

WebUI.click(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/i_keyboard_arrow_down'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/div_Sites'))

WebUI.takeScreenshot()

WebUI.click(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/div_autorenew                              _9363a0'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/input_Search_id1'), 'SetarLab2')

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/input_Search_id1'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/input_Search_id1'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/input_Search_id1'), 'OrionLab')

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/input_Search_id1'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/input_Search_id1'), Keys.chord(Keys.BACK_SPACE))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/i_visibility'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/h3_OrionLab'), 2)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/input_Search_id1'), '100')

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/input_Search_id1'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/input_Search_id1'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/input_Search_id1'), '96')

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/input_Search_id1'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/input_Search_id1'), Keys.chord(Keys.BACK_SPACE))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/i_west'))

WebUI.scrollToElement(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/i_visibility_1'), 0)

WebUI.click(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/i_visibility_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/Fuel/Sites/i_west'))

