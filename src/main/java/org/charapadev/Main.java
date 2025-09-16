package org.charapadev;

import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.parser.PdfTextExtractor;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        PdfReader reader = new PdfReader("vendas-por-produto.pdf");
        int pages = reader.getNumberOfPages();

        for (int i = 1; i <= pages; i++) {
            String content = PdfTextExtractor.getTextFromPage(reader, i);
            System.out.println(content);
        }

        reader.close();
    }
}