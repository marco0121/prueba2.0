package com.prueba21.excelToJson.controller;

import com.prueba21.excelToJson.service.ExcelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/excel")
public class ExcelController {

    @Autowired
    private ExcelService excelService;

    @GetMapping("/json")
    public ResponseEntity<List<Map<String, String>>> getExcelAsJson() throws IOException {
        String filePath = "C:\\Users\\marco\\OneDrive\\Escritorio\\Catálogo.xlsx";
        List<Map<String, String>> jsonData = ExcelService.readExcel(filePath);
        return ResponseEntity.ok(jsonData);
    }
}
