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

WebUI.click(findTestObject('Object Repository/RG/BUTTON REGISTER'))
WebUI.verifyElementPresent(findTestObject('Object Repository/RG/Header text regist account'), 0, FailureHandling.STOP_ON_FAILURE)
WebUI.takeScreenshot()

WebUI.setText(findTestObject('Object Repository/RG/input text'), 'Nurul')
WebUI.setText(findTestObject('Object Repository/RG/input last name'), 'Handayani')
WebUI.setText(findTestObject('Object Repository/RG/input email'), 'nurulhndyni@gmail.com')
WebUI.setText(findTestObject('Object Repository/RG/input telephone'), '081382701288')
WebUI.setText(findTestObject('Object Repository/RG/input password'), '12345678')
WebUI.setText(findTestObject('Object Repository/RG/input confirm'), '12345678')
WebUI.click(findTestObject('Object Repository/RG/Custom control NO'))
WebUI.click(findTestObject('Object Repository/RG/custom control agree'))
WebUI.takeScreenshot()
click(findTestObject('Object Repository/LG/tombol login'))
WebUI.takeScreenshot()

//WebUI.setText(findTestObject('Object Repository/LG/input email'), 'nurulhndyni@gmail.com')
//
//WebUI.setText(findTestObject('Object Repository/LG/input password'), '1234567')
//
//WebUI.click(findTestObject('Object Repository/LG/tombol login'))
//
//WebUI.takeScreenshot()
//
//WebUI.verifyElementPresent(findTestObject('Object Repository/LG/verify login'), 0, FailureHandling.STOP_ON_FAILURE)
//
//WebUI.takeScreenshot()