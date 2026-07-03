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

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/div_Event'))

WebUI.takeScreenshot('C:\\Users\\Admin\\Documents\\Admin_Portal\\Categories\\Event\\screenShot.png')

WebUI.scrollToPosition(0, 9999)

WebUI.scrollToPosition(0, 0)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/categories/Event/input_text'), 'Casino')

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/categories/Event/input_text'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/categories/Event/input_text'), Keys.chord(Keys.BACK_SPACE))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/div_Action_v-input--selection-controls__rip_c74123'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/div_Action_v-input--selection-controls__rip_c74123'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/div_Workshops_v-input--selection-controls___270c88'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/div_Workshops_v-input--selection-controls___270c88'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/div_Business games_v-input--selection-contr_8a6ffe'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/div_Business games_v-input--selection-contr_8a6ffe'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/div_CASINO GAMES_v-input--selection-control_73e21a'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/div_CASINO GAMES_v-input--selection-control_73e21a'))

WebUI.scrollToElement(findTestObject('Object Repository/Admin_Portal/categories/Event/i_edit'), 0)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/i_edit'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/categories/Event/input_Edit Category(Event)_First'), Keys.chord(
        Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/categories/Event/input_Edit Category(Event)_First'), Keys.chord(
        Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/categories/Event/input_Edit Category(Event)_First'), 'Workshops')

WebUI.uploadFile(findTestObject('Object Repository/Admin_Portal/categories/Event/input_text_1'), 'C:\\Users\\Admin\\Downloads\\Workshops.jfif')

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/div_UPDATE'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/button_okay'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/a_Event'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/div_ADD'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/div_Category'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/categories/Event/input_Edit Category(Event)_First'), 'Movie club')

WebUI.uploadFile(findTestObject('Object Repository/Admin_Portal/categories/Event/input_text_1'), 'C:\\Users\\Admin\\Downloads\\movie_club.jfif')

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/button_SUBMIT'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/div_okay'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Event/a_Event'))

