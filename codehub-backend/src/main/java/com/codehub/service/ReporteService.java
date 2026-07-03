package com.codehub.service;

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import com.codehub.model.Proyecto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReporteService {

    private final ProyectoService proyectoService;

    public byte[] generarReporteProyectosPDF() throws IOException {
        List<Proyecto> proyectos = proyectoService.findAllForReport();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        PdfFont boldFont = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
        PdfFont regularFont = PdfFontFactory.createFont(StandardFonts.HELVETICA);

        Paragraph titulo = new Paragraph("CodeHub - Reporte de Proyectos")
                .setFont(boldFont)
                .setFontSize(18)
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(10);
        document.add(titulo);

        Paragraph subtitulo = new Paragraph("Listado completo de proyectos empresariales")
                .setFont(regularFont)
                .setFontSize(11)
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(20)
                .setFontColor(ColorConstants.DARK_GRAY);
        document.add(subtitulo);

        float[] columnWidths = {3, 2, 2, 2, 2};
        Table table = new Table(UnitValue.createPercentArray(columnWidths))
                .useAllAvailableWidth();

        String[] headers = {"Nombre del Proyecto", "Estado", "Fecha Inicio", "Fecha Fin", "Cliente"};
        for (String header : headers) {
            Cell headerCell = new Cell()
                    .add(new Paragraph(header).setFont(boldFont).setFontSize(10))
                    .setBackgroundColor(new DeviceRgb(30, 58, 95))
                    .setFontColor(ColorConstants.WHITE)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setPadding(8);
            table.addHeaderCell(headerCell);
        }

        boolean alternate = false;
        for (Proyecto proyecto : proyectos) {
            String clienteNombre = proyecto.getCliente() != null ? proyecto.getCliente().getNombre() : "Sin asignar";

            String[] rowData = {
                    proyecto.getNombre(),
                    proyecto.getEstado(),
                    proyecto.getFechaInicio(),
                    proyecto.getFechaFin(),
                    clienteNombre
            };

            for (String data : rowData) {
                Cell cell = new Cell()
                        .add(new Paragraph(data != null ? data : "").setFont(regularFont).setFontSize(9))
                        .setPadding(6);
                if (alternate) {
                    cell.setBackgroundColor(new DeviceRgb(240, 244, 248));
                }
                table.addCell(cell);
            }
            alternate = !alternate;
        }

        document.add(table);

        document.add(new Paragraph("\nTotal de proyectos: " + proyectos.size())
                .setFont(boldFont)
                .setFontSize(10)
                .setMarginTop(15));

        document.close();
        return baos.toByteArray();
    }
}
