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

WebUI.click(findTestObject('Object Repository/Admin_Portal/Business_supervisor_ADD/div_Business Supervisor Add'))

String[] walletTypes = ['Misc', 'Fuel', 'Parking', 'Food']

for (String type : walletTypes) {
    // Open Business Supervisor Add page each iteration if needed
    WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/Business_supervisor_ADD/h5_Business Supervisor Add'), 
        1)

    // Fill all required fields again
    WebUI.setText(findTestObject('Object Repository/Admin_Portal/Business_supervisor_ADD/input_text'), '29750')

    WebUI.setEncryptedText(findTestObject('Object Repository/Admin_Portal/Business_supervisor_ADD/input_password'), 'iGDxf8hSRT4=')

    WebUI.setEncryptedText(findTestObject('Object Repository/Admin_Portal/Business_supervisor_ADD/input_password_1'), 'iGDxf8hSRT4=')

    WebUI.setText(findTestObject('Object Repository/Admin_Portal/Business_supervisor_ADD/input_text_1'), '6990180')

    // Open dropdown
    WebUI.click(findTestObject('Object Repository/Admin_Portal/Business_supervisor_ADD/div_Vendor Location is Required_v-select__s_042647'))

    // Select wallet type dynamically
    TestObject walletOption = findTestObject('Object Repository/Admin_Portal/Business_supervisor_ADD/div_walletType', [('walletType') : type])

    WebUI.waitForElementVisible(walletOption, 5)

    WebUI.click(walletOption)

    // Now the button should be enabled
    WebUI.click(findTestObject('Object Repository/Admin_Portal/Business_supervisor_ADD/div_Add New Employee'))

    // Confirm popup
    WebUI.click(findTestObject('Object Repository/Admin_Portal/Business_supervisor_ADD/div_okay'))
	WebUI.click(findTestObject('Admin_Portal/Business_supervisor_ADD/a_Business Supervisor Add'))
    WebUI.delay(2)
}


