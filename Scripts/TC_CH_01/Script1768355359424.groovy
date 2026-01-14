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


WebUI.scrollToElement(findTestObject('Object Repository/PD/text shop now'), 0, FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/PD/text best seller'))

WebUI.verifyElementPresent(findTestObject('Object Repository/PD/text hp'), 0, FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/PD/text hp'))

WebUI.verifyElementPresent(findTestObject('Object Repository/PD/text add to cart'), 0, FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/PD/text add to cart'))

WebUI.takeScreenshot()

//WebUI.delay(5)
//WebUI.waitForPageLoad(20)
//WebUI.verifyElementPresent(findTestObject('Object Repository/LG/dashboard text'), 0, FailureHandling.STOP_ON_FAILURE)
//WebUI.takeScreenshot()
//WebUI.setText(findTestObject('Object Repository/PD/set text search'), 'apple')
//WebUI.click(findTestObject('Object Repository/PD/button serrching'), FailureHandling.STOP_ON_FAILURE)
//WebUI.verifyElementPresent(findTestObject('Object Repository/PD/text apple'), 0, FailureHandling.STOP_ON_FAILURE)
//WebUI.takeScreenshot()

//WebUI.scrollToElement(findTestObject('Object Repository/PD/text ipod nano'), 0, FailureHandling.STOP_ON_FAILURE)
//WebUI.click(findTestObject('Object Repository/PD/text ipod ke3'), FailureHandling.STOP_ON_FAILURE)
//WebUI.verifyElementPresent(findTestObject('Object Repository/PD/button add to cart'), 0, FailureHandling.STOP_ON_FAILURE)
//WebUI.click(findTestObject('Object Repository/PD/button add to cart'), FailureHandling.STOP_ON_FAILURE)
//WebUI.verifyElementPresent(findTestObject('Object Repository/PD/tombol view'), 0, FailureHandling.STOP_ON_FAILURE)
//WebUI.takeScreenshot()

WebUI.click(findTestObject('Object Repository/PD/tombol view'), FailureHandling.STOP_ON_FAILURE)
WebUI.verifyElementPresent(findTestObject('Object Repository/PD/text shopping cart'), 0, FailureHandling.STOP_ON_FAILURE)
WebUI.takeScreenshot()

WebUI.scrollToElement(findTestObject('Object Repository/CH/button continue'), 0, FailureHandling.STOP_ON_FAILURE)
WebUI.click(findTestObject('Object Repository/CH/button continue'), FailureHandling.STOP_ON_FAILURE)
WebUI.verifyElementPresent(findTestObject('Object Repository/CH/text telephone'), 0, FailureHandling.STOP_ON_FAILURE)
WebUI.takeScreenshot()

WebUI.scrollToElement(findTestObject('Object Repository/CH/ceklis agree'), 0, FailureHandling.STOP_ON_FAILURE)
WebUI.click(findTestObject('Object Repository/CH/ceklis agree'), FailureHandling.STOP_ON_FAILURE)
WebUI.takeScreenshot()

WebUI.click(findTestObject('Object Repository/CH/tombol continue'), FailureHandling.STOP_ON_FAILURE)
WebUI.verifyElementPresent(findTestObject('Object Repository/CH/text confirm order'), 0, FailureHandling.STOP_ON_FAILURE)
WebUI.takeScreenshot()

WebUI.click(findTestObject('Object Repository/CH/button confirm order'), FailureHandling.STOP_ON_FAILURE)
WebUI.verifyElementPresent(findTestObject('Object Repository/CH/text page success order'), 0, FailureHandling.STOP_ON_FAILURE)
WebUI.takeScreenshot()
