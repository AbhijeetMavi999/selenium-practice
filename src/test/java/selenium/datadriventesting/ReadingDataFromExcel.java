package selenium.datadriventesting;

//   Excel File -> Workbook -> Sheets -> Rows -> Cells

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;

public class ReadingDataFromExcel {
    public static void main(String[] args) throws IOException {

        FileInputStream fileInputStream = new
                FileInputStream("/home/abhijeet-mavi/IdeaProjects/SeleniumPractice/src/test/java/datadriventesting/Recruiters List.xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook(fileInputStream);

        XSSFSheet sheet = workbook.getSheet("Sheet1");

        // Total number of rows
        int totalNumberOfRows = sheet.getLastRowNum();
//        System.out.println(totalNumberOfRows);

        // Total number of columns
        int totalNumberOfCells = sheet.getRow(1).getLastCellNum();
//        System.out.println(totalNumberOfCells);

        // Read data from Excel
        for(int row=0; row<=totalNumberOfRows; row++) {
            XSSFRow currentRow = sheet.getRow(row);
            for(int col=0; col<totalNumberOfCells; col++) {
                XSSFCell cell = currentRow.getCell(col);
                System.out.print(cell+"\t\t");
            }
            System.out.println();
        }
    }
}
