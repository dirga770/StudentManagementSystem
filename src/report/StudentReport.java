package report;

import model.Student;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentReport {

    public boolean generateStudentReport(List<Student> students) {
        try {
            // Compile JRXML file
            JasperReport jasperReport = JasperCompileManager.compileReport(
                getClass().getResourceAsStream("/reports/student_report.jrxml")
            );

            // Create data source
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(students);

            // Set parameters
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("REPORT_TITLE", "STUDENT DATA REPORT");
            parameters.put("LOGO_IMAGE", getClass().getResourceAsStream("/images/logo.png")); // Add your logo

            // Fill report
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);

            // Export to PDF
            JasperExportManager.exportReportToPdfFile(jasperPrint, "student_report.pdf");

            // Optional: Display report
            JasperViewer.viewReport(jasperPrint, false);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}