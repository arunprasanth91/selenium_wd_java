package utilities;

import io.cucumber.java.sl.Ce;
import org.apache.poi.ss.usermodel.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class ExcelUtils {

    public static void main(String[] args) {
        ExcelUtils excelUtils = new ExcelUtils();
        excelUtils.readExcel(System.getProperty("user.dir")+File.separator+"src/main/resources/exceldata.xlsx","data1");
    }

    public Map<Integer,List<String>> readExcel(String path, String sheetName) {
        try(FileInputStream excelFile = new FileInputStream(new File(path))){
            Workbook workbook = WorkbookFactory.create(excelFile);
            Sheet worksheet = workbook.getSheet(sheetName);
            if (worksheet == null) {
                throw new Exception("worksheet "+sheetName+ " not found");
            }
            Iterator<Row> rowIterator = worksheet.rowIterator();
            // Skip headers;
            rowIterator.next();
            DataFormatter dataFormatter = new DataFormatter();
            Map<Integer,List<String>> excelValues = new LinkedHashMap<>();
            while (rowIterator.hasNext()){
                Row currentRow = rowIterator.next();
                Iterator<Cell> cellIterator = currentRow.cellIterator();
                List<String> cellValues =  new ArrayList<>();
                while (cellIterator.hasNext()) {
                    Cell currentCell = cellIterator.next();
                    String currentCellValue = dataFormatter.formatCellValue(currentCell);
                    System.out.printf("%s,",currentCellValue);
                    cellValues.add(currentCellValue);

                }
                excelValues.put(currentRow.getRowNum(),cellValues);
            }
            System.out.println(Arrays.deepToString(excelValues.values().toArray()));
            return excelValues;
        }catch (IOException e){
            e.printStackTrace();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }


}
