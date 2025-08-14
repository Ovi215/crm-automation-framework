package generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	
	public String  getDataFromPropertiesFile(String key) throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\HP\\eclipse-workspace\\Vtiger-crm\\src\\test\\resources\\commonData.properties");
		Properties p = new Properties();
		p.load(fis);
		String value  = p.getProperty(key);
		return value;
		}
	public String  getDataFromExcellFile(String SheetName, int rownum, int cellNum) throws EncryptedDocumentException, IOException {
		FileInputStream fis1 = new FileInputStream("C:\\Users\\HP\\eclipse-workspace\\Vtiger-crm\\src\\test\\resources\\TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		String value  = wb.getSheet(SheetName).getRow(rownum).createCell(cellNum).getStringCellValue();
		return value;
}
	
 
	
}	


