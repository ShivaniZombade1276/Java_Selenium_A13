package com.crm.File_Utility;

import java.io.FileInputStream;

import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFrom_Excel {
	public static String single(String sheet,int row,int colom ) throws IOException {
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\createAdmin.xlsl");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheet);
		return sh.getRow(row).getCell(colom).toString();
	}

}
