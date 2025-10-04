package com.Utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public FileInputStream fi;
	public FileOutputStream fo;
	public Workbook workbook;
	public Sheet sheet;
	public Row row;
	public Cell cell;
	public CellStyle cellstyle;
	String path;
	
	public ExcelUtility(String path) {
		this.path=path;
	}
	
	public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException {
		fi=new FileInputStream(path);
		workbook=WorkbookFactory.create(fi);
		sheet=workbook.getSheet(sheetName);
		int rowCount=sheet.getLastRowNum();
		workbook.close();
		fi.close();
		return rowCount;
	}
	public int getCellCount(String sheetName,int rowNo) throws EncryptedDocumentException, IOException {
		fi=new FileInputStream(path);
		workbook=WorkbookFactory.create(fi);
		sheet=workbook.getSheet(sheetName);
		row=sheet.getRow(rowNo);
		int cellCount=row.getLastCellNum();
		workbook.close();
		fi.close();
		return cellCount;
	}
	public String getCellData(String sheetName,int rowNo,int cellNo) throws EncryptedDocumentException, IOException {
		fi=new FileInputStream(path);
		workbook=WorkbookFactory.create(fi);
		sheet=workbook.getSheet(sheetName);
		row=sheet.getRow(rowNo);
		cell=row.getCell(cellNo);
		DataFormatter fr=new DataFormatter();
		String data;
		try {
			data=fr.formatCellValue(cell);
		}
		catch(Exception e){
			data="";
		}
		workbook.close();
		fi.close();
		return data;
		
	}
	public void setCellData(String sheetName,int rowNo,int cellNo,String data) throws IOException {
		File xlFile=new File(path);
		if(!xlFile.exists()) {
			workbook=WorkbookFactory.create(true);
			fo=new FileOutputStream(path);
			workbook.write(fo);
			fo.close();
		}
		fi=new FileInputStream(path);
		workbook=WorkbookFactory.create(fi);
		if(workbook.getSheetIndex(sheetName)==-1) {
			workbook.createSheet(sheetName);
		}
		sheet=workbook.getSheet(sheetName);
		if(sheet.getRow(rowNo)==null) {
			sheet.createRow(rowNo);
		}
		row=sheet.getRow(rowNo);
		cell=row.createCell(cellNo);
		cell.setCellValue(data);
		fo=new FileOutputStream(path);
		workbook.write(fo);
		fi.close();
		fo.close();
	}
	
	
}
