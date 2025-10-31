package com.Parcial_Multiplataforma.SysGestion.controller;

import com.Parcial_Multiplataforma.SysGestion.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
@Tag(name = "Reportes", description = "API para generación de reportes en PDF y Excel. Requiere rol ADMIN o PROFESSOR")
@SecurityRequirement(name = "bearerAuth")
public class ReportController {

    private final ReportService reportService;

    @Operation(summary = "Generar reporte PDF de estudiantes", description = "Genera y descarga un reporte en PDF con la lista de todos los estudiantes")
    @ApiResponse(responseCode = "200", description = "Reporte PDF generado exitosamente")
    @GetMapping("/students/pdf")
    public ResponseEntity<byte[]> generateStudentsPDF() throws IOException {
        byte[] pdfBytes = reportService.generateStudentsPDFReport();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=estudiantes.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }

    @Operation(summary = "Generar reporte PDF de cursos", description = "Genera y descarga un reporte en PDF con la lista de todos los cursos")
    @ApiResponse(responseCode = "200", description = "Reporte PDF generado exitosamente")
    @GetMapping("/courses/pdf")
    public ResponseEntity<byte[]> generateCoursesPDF() throws IOException {
        byte[] pdfBytes = reportService.generateCoursesPDFReport();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=cursos.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }

    @Operation(summary = "Generar reporte PDF de calificaciones", description = "Genera y descarga un reporte en PDF con todas las calificaciones")
    @ApiResponse(responseCode = "200", description = "Reporte PDF generado exitosamente")
    @GetMapping("/grades/pdf")
    public ResponseEntity<byte[]> generateGradesPDF() throws IOException {
        byte[] pdfBytes = reportService.generateGradesPDFReport();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=calificaciones.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }

    @Operation(summary = "Generar reporte Excel de estudiantes", description = "Genera y descarga un reporte en Excel con la lista de todos los estudiantes")
    @ApiResponse(responseCode = "200", description = "Reporte Excel generado exitosamente")
    @GetMapping("/students/excel")
    public ResponseEntity<byte[]> generateStudentsExcel() throws IOException {
        byte[] excelBytes = reportService.generateStudentsExcelReport();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=estudiantes.xlsx")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(excelBytes);
    }

    @Operation(summary = "Generar reporte Excel de cursos", description = "Genera y descarga un reporte en Excel con la lista de todos los cursos")
    @ApiResponse(responseCode = "200", description = "Reporte Excel generado exitosamente")
    @GetMapping("/courses/excel")
    public ResponseEntity<byte[]> generateCoursesExcel() throws IOException {
        byte[] excelBytes = reportService.generateCoursesExcelReport();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=cursos.xlsx")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(excelBytes);
    }

    @Operation(summary = "Generar reporte Excel de calificaciones", description = "Genera y descarga un reporte en Excel con todas las calificaciones")
    @ApiResponse(responseCode = "200", description = "Reporte Excel generado exitosamente")
    @GetMapping("/grades/excel")
    public ResponseEntity<byte[]> generateGradesExcel() throws IOException {
        byte[] excelBytes = reportService.generateGradesExcelReport();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=calificaciones.xlsx")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(excelBytes);
    }
}

