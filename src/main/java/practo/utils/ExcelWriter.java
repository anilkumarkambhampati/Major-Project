package practo.utils;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class ExcelWriter {

    private Workbook workbook;

    public ExcelWriter() {
        this.workbook = new XSSFWorkbook();
    }

    public void writeListToSheet(String sheetName, String header, List<String> data, String filePath) throws IOException {
        Sheet sheet = workbook.createSheet(sheetName);

        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue(header);

        int rowIndex = 1;
        for (String value : data) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(value);
        }

        FileOutputStream fileOut = new FileOutputStream(filePath);
        workbook.write(fileOut);
        fileOut.close();
    }

    public void closeWorkbook() throws IOException {
        if (workbook != null) {
            workbook.close();
        }
    }
}
