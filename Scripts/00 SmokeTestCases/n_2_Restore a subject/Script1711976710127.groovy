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
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW

def subject_matrix_url = GlobalVariable.lc_url + '/ListStudySubjects'

def subject = 'subject_del_rest'

WebUI.navigateToUrl(subject_matrix_url)

WebUI.click(findTestObject('Page_LibreClinica/subject_matrix_filter'))

WebUI.setText(findTestObject('Page_LibreClinica/input_Actions_filter'), subject)

WebUI.sendKeys(findTestObject('Page_LibreClinica/input_Actions_filter'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Object Repository/Page_LibreClinica/img_ViewEnter Data_bt_Restore1'))

WebUI.click(findTestObject('Object Repository/Page_LibreClinica/input_available_submit'))

WebUI.acceptAlert()

WebUI.waitForPageLoad(1)

WebUI.verifyTextPresent('has been restored', false)

