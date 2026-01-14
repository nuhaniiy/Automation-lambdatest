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

WebUI.openBrowser('')

WebUI.navigateToUrl(GlobalVariable.lambdatest)

WebUI.maximizeWindow()

WebUI.verifyElementPresent(findTestObject('Object Repository/LG/myaccount dashboard'), 0, FailureHandling.STOP_ON_FAILURE)

WebUI.takeScreenshot()

WebUI.click(findTestObject('Object Repository/LG/myaccount dashboard'))

WebUI.takeScreenshot()

WebUI.setText(findTestObject('Object Repository/LG/input email'), 'nurulhndyni@gmail.com')

WebUI.setText(findTestObject('Object Repository/LG/input password'), '1234567')

WebUI.click(findTestObject('Object Repository/LG/tombol login'))

WebUI.takeScreenshot()

WebUI.verifyElementPresent(findTestObject('Object Repository/LG/verify login'), 0, FailureHandling.STOP_ON_FAILURE)

WebUI.takeScreenshot()


WebUI.click(findTestObject('Object Repository/PD/text home'))
WebUI.verifyElementPresent(findTestObject('Object Repository/LG/dashboard text'), 0, FailureHandling.STOP_ON_FAILURE)
WebUI.takeScreenshot()

WebUI.setText(findTestObject('Object Repository/hp/kolom searching test'), 'APPLE')
WebUI.click(findTestObject('Object Repository/hp/button search'), FailureHandling.STOP_ON_FAILURE)
WebUI.verifyElementPresent(findTestObject('Object Repository/hp/label search'), 0, FailureHandling.STOP_ON_FAILURE)
WebUI.takeScreenshot()

WebUI.scrollToElement(findTestObject('Object Repository/PD/text ipod nano'), 0, FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/PD/text ipod nano'), FailureHandling.STOP_ON_FAILURE)
WebUI.verifyElementPresent(findTestObject('Object Repository/WL/button wishlist'), 0, FailureHandling.STOP_ON_FAILURE)
WebUI.takeScreenshot()

WebUI.click(findTestObject('Object Repository/WL/button wishlist'), FailureHandling.STOP_ON_FAILURE)
WebUI.verifyElementPresent(findTestObject('Object Repository/WL/button view'), 0, FailureHandling.STOP_ON_FAILURE)
WebUI.takeScreenshot()

WebUI.click(findTestObject('Object Repository/WL/button view'), FailureHandling.STOP_ON_FAILURE)
WebUI.verifyElementPresent(findTestObject('Object Repository/WL/text my wish list'), 0, FailureHandling.STOP_ON_FAILURE)
WebUI.takeScreenshot()

