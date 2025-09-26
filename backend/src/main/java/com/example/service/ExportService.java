package com.example.service;

import com.example.entity.EvaluationRecord;
import com.example.entity.Employee;
import com.example.repository.EvaluationRecordRepository;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ExportService {
    
    @Autowired
    private EvaluationRecordRepository evaluationRecordRepository;
    
    public byte[] exportEmployeeEvaluationReport(Long employeeId, LocalDate evaluationMonth) throws IOException {
        List<EvaluationRecord> records = evaluationRecordRepository.findByEmployeeIdAndEvaluationMonth(employeeId, evaluationMonth);
        
        if (records.isEmpty()) {
            return new byte[0];
        }
        
        Employee employee = records.get(0).getEmployee();
        
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("员工考核明细");
        
        // 创建样式
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);
        headerStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);
        
        CellStyle dataStyle = workbook.createCellStyle();
        dataStyle.setBorderBottom(BorderStyle.THIN);
        dataStyle.setBorderTop(BorderStyle.THIN);
        dataStyle.setBorderRight(BorderStyle.THIN);
        dataStyle.setBorderLeft(BorderStyle.THIN);
        
        // 创建标题行
        Row titleRow = sheet.createRow(0);
        Cell titleCell = titleRow.createCell(0);
        titleCell.setCellValue("员工考核明细报表");
        titleCell.setCellStyle(headerStyle);
        
        // 员工信息
        Row employeeInfoRow1 = sheet.createRow(2);
        employeeInfoRow1.createCell(0).setCellValue("员工姓名:");
        employeeInfoRow1.createCell(1).setCellValue(employee.getName());
        employeeInfoRow1.createCell(3).setCellValue("工号:");
        employeeInfoRow1.createCell(4).setCellValue(employee.getEmployeeNumber());
        
        Row employeeInfoRow2 = sheet.createRow(3);
        employeeInfoRow2.createCell(0).setCellValue("部门:");
        employeeInfoRow2.createCell(1).setCellValue(employee.getDepartment().getName());
        employeeInfoRow2.createCell(3).setCellValue("考核月份:");
        employeeInfoRow2.createCell(4).setCellValue(evaluationMonth.format(DateTimeFormatter.ofPattern("yyyy年MM月")));
        
        // 表头
        Row headerRow = sheet.createRow(5);
        String[] headers = {"序号", "标准分类", "标准内容", "评分参考值", "评分值", "备注"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        
        // 数据行
        double totalScore = 0.0;
        for (int i = 0; i < records.size(); i++) {
            EvaluationRecord record = records.get(i);
            Row dataRow = sheet.createRow(6 + i);
            
            dataRow.createCell(0).setCellValue(i + 1);
            dataRow.createCell(1).setCellValue(record.getStandard().getCategory());
            dataRow.createCell(2).setCellValue(record.getStandard().getContent());
            dataRow.createCell(3).setCellValue(record.getStandard().getReferenceValue() != null ? record.getStandard().getReferenceValue() : "");
            dataRow.createCell(4).setCellValue(record.getScore());
            dataRow.createCell(5).setCellValue(record.getRemark() != null ? record.getRemark() : "");
            
            totalScore += record.getScore();
            
            // 设置样式
            for (int j = 0; j < 6; j++) {
                dataRow.getCell(j).setCellStyle(dataStyle);
            }
        }
        
        // 总分行
        Row totalRow = sheet.createRow(6 + records.size() + 1);
        totalRow.createCell(0).setCellValue("总分:");
        totalRow.createCell(1).setCellValue(totalScore);
        
        // 设置列宽
        sheet.setColumnWidth(0, 2000);
        sheet.setColumnWidth(1, 3000);
        sheet.setColumnWidth(2, 8000);
        sheet.setColumnWidth(3, 6000);
        sheet.setColumnWidth(4, 2000);
        sheet.setColumnWidth(5, 4000);
        
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.write(outputStream);
        workbook.close();
        
        return outputStream.toByteArray();
    }
}