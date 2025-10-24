package com.actitime.generic;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class FileLib{
	public String ReadPropertyData(String key) throws IOException{
	
		FileInputStream fis=new FileInputStream("./data/commondata.properties");
		Properties p=new Properties();
		p.load(fis);
		String data=p.getProperty(key);
		return data;
		
	}
	public  String readExcelData(String sheetname,int row,int cell, Object WorkbookFactory) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./data/Testscript.xlsx");
		Workbook wb= ((WorkbookFactory) WorkbookFactory).create(fis);
		String data= wb.getSheet(sheetname).getRow(row).getCell(cell).getStringCellValue();
		return data;
		
	}
	public  void WriteExcelData(String sheetname,int row,int cell,String value) throws IOException
	{
		FileInputStream fis=new FileInputStream("./data/Testscript.xlsx");
	    Workbook wb=WorkbookFactory.create(fis);
	    wb.getSheet(sheetname).getRow(row).createCell(cell).setCellValue(value);
		FileOutputStream fos=new FileOutputStream("./data/Testscript.xlsx");
		wb.write(fos);
		wb.close();
		
	}

}
