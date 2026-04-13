package ficheros0.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;

public class LectorWord {
    public static void main(String[] args) {
        File archivoWord = new File("documento_generado.docx");

        // ==========================================
        // FASE 1: CREAR Y ESCRIBIR EL WORD
        // ==========================================
        System.out.println("Generando documento Word...");

        try (XWPFDocument documentoNuevo = new XWPFDocument();
             FileOutputStream fos = new FileOutputStream(archivoWord)) {

            // Creamos un párrafo
            XWPFParagraph parrafo1 = documentoNuevo.createParagraph();

            // Creamos un "Run" (un tramo de texto) para darle formato
            XWPFRun run1 = parrafo1.createRun();
            run1.setText("¡Hola, clase! Este documento ha sido generado desde Java.");
            run1.setBold(true);
            run1.setFontSize(14);

            // Creamos otro párrafo
            XWPFParagraph parrafo2 = documentoNuevo.createParagraph();
            XWPFRun run2 = parrafo2.createRun();
            run2.setText("Apache POI nos permite manipular archivos de Office fácilmente.");
            run2.setItalic(true);

            // Guardamos el documento en el disco duro
            documentoNuevo.write(fos);
            System.out.println("Archivo creado exitosamente en: " + archivoWord.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("Error al crear el archivo: " + e.getMessage());
        }

        // ==========================================
        // FASE 2: LEER EL WORD RECIÉN CREADO
        // ==========================================
        System.out.println("\n Leyendo el contenido del documento...");

        try (FileInputStream fis = new FileInputStream(archivoWord);
             XWPFDocument documentoLeido = new XWPFDocument(fis)) {

            List<XWPFParagraph> parrafos = documentoLeido.getParagraphs();

            for (XWPFParagraph parrafo : parrafos) {
                System.out.println("-> " + parrafo.getText());
            }

            System.out.println("Lectura completada.");

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}