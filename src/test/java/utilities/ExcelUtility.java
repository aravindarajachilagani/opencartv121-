package utilities;
	
		
		import java.io.File;
		import java.io.FileInputStream;
		import java.io.FileOutputStream;
		import java.io.IOException;

		import org.apache.poi.ss.usermodel.CellStyle;
		import org.apache.poi.ss.usermodel.DataFormatter;
		import org.apache.poi.xssf.usermodel.XSSFCell;
		import org.apache.poi.xssf.usermodel.XSSFRow;
		import org.apache.poi.xssf.usermodel.XSSFSheet;
		import org.apache.poi.xssf.usermodel.XSSFWorkbook;

		public class ExcelUtility {

		    private FileInputStream fi;
		    private FileOutputStream fo;
		    private XSSFWorkbook workbook;
		    private XSSFSheet sheet;
		    private XSSFRow row;
		    private XSSFCell cell;
		    private CellStyle style;

		    private String path;

		    public ExcelUtility(String path) {
		        this.path = path;
		    }

		    // Get total number of rows in a sheet
		    public int getRowCount(String sheetName) throws IOException {
		        fi = new FileInputStream(path);
		        workbook = new XSSFWorkbook(fi);
		        sheet = workbook.getSheet(sheetName);
		        int rowCount = sheet.getLastRowNum();
		        workbook.close();
		        fi.close();
		        return rowCount;
		    }

		    // Get total number of cells in a row
		    public int getCellCount(String sheetName, int rowNum) throws IOException {
		        fi = new FileInputStream(path);
		        workbook = new XSSFWorkbook(fi);
		        sheet = workbook.getSheet(sheetName);
		        row = sheet.getRow(rowNum);
		        int cellCount = row.getLastCellNum();
		        workbook.close();
		        fi.close();
		        return cellCount;
		    }

		    // Get data from a specific cell
		    public String getCellData(String sheetName, int rowNum, int colNum) throws IOException {
		        fi = new FileInputStream(path);
		        workbook = new XSSFWorkbook(fi);
		        sheet = workbook.getSheet(sheetName);
		        row = sheet.getRow(rowNum);
		        cell = row.getCell(colNum);
		        DataFormatter formatter = new DataFormatter();
		        String data;
		        try {
		            data = formatter.formatCellValue(cell);
		        } catch (Exception e) {
		            data = "";
		        }
		        workbook.close();
		        fi.close();
		        return data;
		    }

		    // Set data into a specific cell
		    public void setCellData(String sheetName, int rowNum, int colNum, String data) throws IOException {
		        File xlFile = new File(path);
		        if (!xlFile.exists()) {
		            workbook = new XSSFWorkbook();
		            fo = new FileOutputStream(path);
		            workbook.write(fo);
		            workbook.close();
		            fo.close();
		        }

		        fi = new FileInputStream(path);
		        workbook = new XSSFWorkbook(fi);
		        fi.close();

		        if (workbook.getSheetIndex(sheetName) == -1) {
		            workbook.createSheet(sheetName);
		        }

		        sheet = workbook.getSheet(sheetName);

		        if (sheet.getRow(rowNum) == null) {
		            sheet.createRow(rowNum);
		        }

		        row = sheet.getRow(rowNum);
		        cell = row.createCell(colNum);
		        cell.setCellValue(data);

		        fo = new FileOutputStream(path);
		        workbook.write(fo);
		        workbook.close();
		        fo.close();
		    }
		}



	    