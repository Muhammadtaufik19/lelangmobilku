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

WebUI.verifyElementPresent(findTestObject('Object Repository/Register/Info No Rekening'), 0)

WebUI.takeScreenshot()

WebUI.setText(findTestObject('Object Repository/Register/Data Pembayaran/No Rekening'), GlobalVariable.nomorRekening)

WebUI.click(findTestObject('Object Repository/Register/Data Pembayaran/Pilih Bank'))

WebUI.click(findTestObject('Object Repository/Register/2.Drobdown/Pilih Data Drobdown',['li' : GlobalVariable.pilihBank]))

WebUI.setText(findTestObject('Object Repository/Register/Data Pembayaran/Nama Pemilik Rek'), GlobalVariable.namaPemilikRek)

WebUI.click(findTestObject('Object Repository/Register/Data Pembayaran/Sumber Dana'))

WebUI.click(findTestObject('Object Repository/Register/2.Drobdown/Pilih Data Drobdown',['li' : GlobalVariable.sumberDana]))

WebUI.click(findTestObject('Object Repository/Register/Data Pembayaran/Metode Pembayaran'))

WebUI.click(findTestObject('Object Repository/Register/2.Drobdown/Pilih Data Drobdown',['li' : GlobalVariable.metodePembayaran]))

WebUI.takeScreenshot()

WebUI.click(findTestObject('Object Repository/Register/Data Pembayaran/Daftar'))


String success = WebUI.getText(findTestObject('Object Repository/Register/Data Pembayaran/Sucess'))

println("Actual Text: " + success)

assert success == 'Data baru berhasil ditambahkan'

