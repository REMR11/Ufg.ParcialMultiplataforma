package com.Parcial_Multiplataforma.SysGestion.service;

import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.Parcial_Multiplataforma.SysGestion.dto.*;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final GradeService gradeService;
    private final ProfessorService professorService;

    public byte[] generateStudentsPDFReport() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        // Título
        Paragraph title = new Paragraph("Reporte de Estudiantes")
                .setFontSize(18)
                .setBold()
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(20);
        document.add(title);

        // Fecha
        Paragraph date = new Paragraph("Fecha: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                .setMarginBottom(20);
        document.add(date);

        // Tabla
        List<StudentDTO> students = studentService.findAll();
        float[] columnWidths = {1, 3, 3, 3};
        Table table = new Table(columnWidths);
        
        // Encabezados
        table.addHeaderCell(new com.itextpdf.layout.element.Cell().add(new Paragraph("ID")).setBackgroundColor(ColorConstants.LIGHT_GRAY));
        table.addHeaderCell(new com.itextpdf.layout.element.Cell().add(new Paragraph("Nombre"))).setBackgroundColor(ColorConstants.LIGHT_GRAY);
        table.addHeaderCell(new com.itextpdf.layout.element.Cell().add(new Paragraph("Apellido"))).setBackgroundColor(ColorConstants.LIGHT_GRAY);
        table.addHeaderCell(new com.itextpdf.layout.element.Cell().add(new Paragraph("Email"))).setBackgroundColor(ColorConstants.LIGHT_GRAY);

        // Datos
        for (StudentDTO student : students) {
            table.addCell(new com.itextpdf.layout.element.Cell().add(new Paragraph(String.valueOf(student.getId()))));
            table.addCell(new com.itextpdf.layout.element.Cell().add(new Paragraph(student.getFirstName())));
            table.addCell(new com.itextpdf.layout.element.Cell().add(new Paragraph(student.getLastName())));
            table.addCell(new com.itextpdf.layout.element.Cell().add(new Paragraph(student.getEmail() != null ? student.getEmail() : "")));
        }

        document.add(table);
        document.close();

        return baos.toByteArray();
    }

    public byte[] generateCoursesPDFReport() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        Paragraph title = new Paragraph("Reporte de Cursos")
                .setFontSize(18)
                .setBold()
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(20);
        document.add(title);

        Paragraph date = new Paragraph("Fecha: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                .setMarginBottom(20);
        document.add(date);

        List<CourseDTO> courses = courseService.findAll();
        float[] columnWidths = {1, 3, 2};
        Table table = new Table(columnWidths);

        table.addHeaderCell(new com.itextpdf.layout.element.Cell().add(new Paragraph("ID"))).setBackgroundColor(ColorConstants.LIGHT_GRAY);
        table.addHeaderCell(new com.itextpdf.layout.element.Cell().add(new Paragraph("Nombre"))).setBackgroundColor(ColorConstants.LIGHT_GRAY);
        table.addHeaderCell(new com.itextpdf.layout.element.Cell().add(new Paragraph("Profesor"))).setBackgroundColor(ColorConstants.LIGHT_GRAY);

        for (CourseDTO course : courses) {
            table.addCell(new com.itextpdf.layout.element.Cell().add(new Paragraph(String.valueOf(course.getId()))));
            table.addCell(new com.itextpdf.layout.element.Cell().add(new Paragraph(course.getName())));
            table.addCell(new com.itextpdf.layout.element.Cell().add(new Paragraph(course.getProfessorName() != null ? course.getProfessorName() : "Sin asignar")));
        }

        document.add(table);
        document.close();

        return baos.toByteArray();
    }

    public byte[] generateGradesPDFReport() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        Paragraph title = new Paragraph("Reporte de Calificaciones")
                .setFontSize(18)
                .setBold()
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(20);
        document.add(title);

        Paragraph date = new Paragraph("Fecha: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                .setMarginBottom(20);
        document.add(date);

        List<GradeDTO> grades = gradeService.findAll();
        float[] columnWidths = {1, 3, 3, 1};
        Table table = new Table(columnWidths);

        table.addHeaderCell(new com.itextpdf.layout.element.Cell().add(new Paragraph("ID"))).setBackgroundColor(ColorConstants.LIGHT_GRAY);
        table.addHeaderCell(new com.itextpdf.layout.element.Cell().add(new Paragraph("Estudiante"))).setBackgroundColor(ColorConstants.LIGHT_GRAY);
        table.addHeaderCell(new com.itextpdf.layout.element.Cell().add(new Paragraph("Curso"))).setBackgroundColor(ColorConstants.LIGHT_GRAY);
        table.addHeaderCell(new com.itextpdf.layout.element.Cell().add(new Paragraph("Calificación"))).setBackgroundColor(ColorConstants.LIGHT_GRAY);

        for (GradeDTO grade : grades) {
            table.addCell(new com.itextpdf.layout.element.Cell().add(new Paragraph(String.valueOf(grade.getId()))));
            table.addCell(new com.itextpdf.layout.element.Cell().add(new Paragraph(grade.getStudentName())));
            table.addCell(new com.itextpdf.layout.element.Cell().add(new Paragraph(grade.getCourseName())));
            table.addCell(new com.itextpdf.layout.element.Cell().add(new Paragraph(String.valueOf(grade.getGrade()))));
        }

        document.add(table);
        document.close();

        return baos.toByteArray();
    }

    public byte[] generateStudentsExcelReport() throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Estudiantes");

        // Estilo para encabezados
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        // Crear encabezados
        Row headerRow = sheet.createRow(0);
        String[] headers = {"ID", "Nombre", "Apellido", "Email"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        // Datos
        List<StudentDTO> students = studentService.findAll();
        int rowNum = 1;
        for (StudentDTO student : students) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(student.getId());
            row.createCell(1).setCellValue(student.getFirstName());
            row.createCell(2).setCellValue(student.getLastName());
            row.createCell(3).setCellValue(student.getEmail() != null ? student.getEmail() : "");
        }

        // Ajustar ancho de columnas
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        workbook.write(baos);
        workbook.close();

        return baos.toByteArray();
    }

    public byte[] generateCoursesExcelReport() throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Cursos");

        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        Row headerRow = sheet.createRow(0);
        String[] headers = {"ID", "Nombre", "Profesor"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        List<CourseDTO> courses = courseService.findAll();
        int rowNum = 1;
        for (CourseDTO course : courses) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(course.getId());
            row.createCell(1).setCellValue(course.getName());
            row.createCell(2).setCellValue(course.getProfessorName() != null ? course.getProfessorName() : "Sin asignar");
        }

        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        workbook.write(baos);
        workbook.close();

        return baos.toByteArray();
    }

    public byte[] generateGradesExcelReport() throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Calificaciones");

        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        Row headerRow = sheet.createRow(0);
        String[] headers = {"ID", "Estudiante", "Curso", "Calificación"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        List<GradeDTO> grades = gradeService.findAll();
        int rowNum = 1;
        for (GradeDTO grade : grades) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(grade.getId());
            row.createCell(1).setCellValue(grade.getStudentName());
            row.createCell(2).setCellValue(grade.getCourseName());
            row.createCell(3).setCellValue(grade.getGrade());
        }

        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        workbook.write(baos);
        workbook.close();

        return baos.toByteArray();
    }
}

