/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author user
 */
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;

import java.io.File;
import java.nio.file.Path;

public class BarcodeGenerator {

    public static void generateBarcode(String nim, String filePath) {
        try {
            BitMatrix matrix = new MultiFormatWriter().encode(nim, BarcodeFormat.CODE_128, 300, 100);
            Path path = new File(filePath).toPath();
            MatrixToImageWriter.writeToPath(matrix, "PNG", path);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

