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

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_Pay.aw'), 3)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_Hi, brijeshadmin diksha'), 3)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/span_brijeshadmin diksha'), 2)

WebUI.click(findTestObject('Object Repository/Admin_Portal/span_brijeshadmin diksha'), FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Settings'))

WebUI.navigateToUrl('https://stg-admin.pay.aw/settings')

WebUI.click(findTestObject('Object Repository/Admin_Portal/i_chevron_right'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_English'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Spanish'))

WebUI.setEncryptedText(findTestObject('Object Repository/Admin_Portal/input_Enter Password_passwords'), 'iGDxf8hSRT4=')

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_update'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Okay'))

WebUI.navigateToUrl('https://stg-admin.pay.aw/settings')

WebUI.click(findTestObject('Object Repository/Admin_Portal/i_chevron_right'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Spanish_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_English_1'))

WebUI.setEncryptedText(findTestObject('Object Repository/Admin_Portal/input_Enter Password_passwords'), 'iGDxf8hSRT4=')

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_actualizar'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Okay'))

WebUI.navigateToUrl('https://stg-admin.pay.aw/settings')

WebUI.closeBrowser()

