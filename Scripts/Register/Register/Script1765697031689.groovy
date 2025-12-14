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
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration

String projectDir = RunConfiguration.getProjectDir()

String filePath = projectDir + '/Data Files/ktp.jpg'

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.url)

WebUI.verifyElementVisible(findTestObject('Object Repository/Register/Daftar Sekarang'))

WebUI.click(findTestObject('Object Repository/Register/Daftar Sekarang'))

WebUI.verifyElementVisible(findTestObject('Object Repository/Register/Form Pendaftaran'))

WebUI.takeScreenshot()

WebUI.setText(findTestObject('Object Repository/Register/Nama Depan'), GlobalVariable.namaDepan)

WebUI.setText(findTestObject('Object Repository/Register/Nama Belakang'), GlobalVariable.namaBelakang)

WebUI.setText(findTestObject('Object Repository/Register/Tempat Lahir'), GlobalVariable.tempatLahir)

WebUI.callTestCase(findTestCase('Register/Tanggal'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.scrollToElement(findTestObject('Object Repository/Register/No KTP'), 5)


String generateRandomKTP() {
	String ktp = ""
	Random rand = new Random()
	for (int i = 0; i < 16; i++) {
		ktp += rand.nextInt(10)
	}
	return ktp
}

String noKTP = generateRandomKTP()

WebUI.setText(findTestObject('Object Repository/Register/No KTP'), noKTP)


//WebUI.setText(findTestObject('Object Repository/Register/No KTP'), GlobalVariable.noKTP)

WebUI.delay(3)

WebUI.uploadFile(findTestObject('Object Repository/Register/Upload File'), filePath)

WebUI.scrollToElement(findTestObject('Object Repository/Register/Checkbox KTP'), 5)

TestObject checkbox = findTestObject('Object Repository/Register/Checkbox KTP')

if (!(WebUI.verifyElementChecked(checkbox, 1, FailureHandling.OPTIONAL))) {
    WebUI.click(checkbox)
}

//Pekerjaan
WebUI.scrollToElement(findTestObject('Object Repository/Register/Pekerjaan'), 5)

WebUI.click(findTestObject('Object Repository/Register/Pekerjaan'))

WebUI.click(findTestObject('Object Repository/Register/2.Drobdown/Pilih Data Drobdown', [('li') : GlobalVariable.pekerjaan]))

WebUI.setText(findTestObject('Object Repository/Register/Nama Perusahaan'), GlobalVariable.namaPeru)

WebUI.setText(findTestObject('Object Repository/Register/Alamat Perusahaan'), GlobalVariable.alamatPeru)

WebUI.setText(findTestObject('Object Repository/Register/No Telepon Perusahaan'), GlobalVariable.noTelefonPeru)

//Alamat
WebUI.scrollToElement(findTestObject('Object Repository/Register/Provinsi'), 5)

WebUI.click(findTestObject('Object Repository/Register/Provinsi'))

WebUI.click(findTestObject('Object Repository/Register/2.Drobdown/Pilih Data Drobdown', [('li') : GlobalVariable.provinsi]))

WebUI.delay(2)

WebUI.click(findTestObject('Object Repository/Register/Kota'))

WebUI.click(findTestObject('Object Repository/Register/2.Drobdown/Pilih Data Drobdown', [('li') : GlobalVariable.kota]))

WebUI.setText(findTestObject('Object Repository/Register/Alamat Domisili'), GlobalVariable.alamatDomisili)

WebUI.setText(findTestObject('Object Repository/Register/No Telepon'), GlobalVariable.noTelepon)

//Kendaraan
WebUI.scrollToElement(findTestObject('Object Repository/Register/Jenis Kendaraan'), 5)

WebUI.click(findTestObject('Object Repository/Register/Jenis Kendaraan'))

WebUI.click(findTestObject('Object Repository/Register/2.Drobdown/Pilih Data Drobdown', [('li') : GlobalVariable.jenisKendaraan]))

WebUI.click(findTestObject('Object Repository/Register/Pilih Kendaraan'))

WebUI.click(findTestObject('Object Repository/Register/2.Drobdown/Pilih Data Drobdown', [('li') : GlobalVariable.kendaraanDicari]))

WebUI.click(findTestObject('Object Repository/Register/Tujuan Pembelian'))

WebUI.click(findTestObject('Object Repository/Register/2.Drobdown/Pilih Data Drobdown', [('li') : GlobalVariable.tujuanPembelian]))

WebUI.scrollToElement(findTestObject('Object Repository/Register/Email'), 5)

WebUI.setText(findTestObject('Object Repository/Register/Email'), GlobalVariable.email)

WebUI.setText(findTestObject('Object Repository/Register/Kata Sandi'), GlobalVariable.sandi)

WebUI.setText(findTestObject('Object Repository/Register/Konfirmasi Sandi'), GlobalVariable.konfirSandi)

WebUI.delay(2)

WebUI.takeScreenshot()

WebUI.scrollToElement(findTestObject('Object Repository/Register/Selanjutnya'), 5)

WebUI.click(findTestObject('Object Repository/Register/Selanjutnya'))

WebUI.callTestCase(findTestCase('Register/Data Pembayaran'), [:], FailureHandling.STOP_ON_FAILURE)

