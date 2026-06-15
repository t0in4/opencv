package opencv;

import nu.pattern.OpenCV;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Scalar;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class Main {
    /*static {
        // load the OpenCV native library
        //System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
        OpenCV.loadLocally();
    }*/
    static {
        try {
            // 1. Define the path inside the JAR based on your grep output
            String resourcePath = "/nu/pattern/opencv/linux/x86_64/libopencv_java490.so";

            // 2. Extract to a temporary file
            InputStream is = Main.class.getResourceAsStream(resourcePath);
            if (is == null) {
                throw new RuntimeException("Native library not found at: " + resourcePath);
            }

            Path tempLib = Files.createTempFile("libopencv_java490", ".so");
            Files.copy(is, tempLib, StandardCopyOption.REPLACE_EXISTING);
            tempLib.toFile().deleteOnExit(); // Clean up on exit

            // 3. Load the extracted file explicitly
            System.load(tempLib.toAbsolutePath().toString());

            System.out.println("OpenCV native library loaded successfully from: " + tempLib);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load OpenCV native library", e);
        }
    }
    public static void main(String[] args) {
        System.out.println("OpenCV Version: " + Core.VERSION);
        String dir = "images/";
        Path imagePath = Paths.get(dir, "image.jpg").toAbsolutePath().normalize();
        Path savePath = Paths.get(dir, "image2.jpg").toAbsolutePath().normalize();
        Path savePath2 = Paths.get(dir, "image3.jpg").toAbsolutePath().normalize();
        Path savePath3 = Paths.get(dir, "image4.jpg").toAbsolutePath().normalize();
        Path savePath4 = Paths.get(dir, "image5.jpg").toAbsolutePath().normalize();
        OpenCVMain openCVMain = new OpenCVMain();

        Mat image = openCVMain.loadImage(imagePath);
        if (image.empty()) {
            System.out.println("Error: Image not found or could not be loaded.");
            return;
        }

        Mat greyscale = openCVMain.toGreyScale(image);
        Mat resizeImage = openCVMain.resize(image, 0.5);
        CropResult cropImage = openCVMain.centerCrop(image, 200);
        Mat border = openCVMain.drawRectangleWithText(image, cropImage.rect, new Scalar(0,255,0), "Cropped Area");

        openCVMain.saveImage(greyscale, savePath);
        openCVMain.saveImage(resizeImage, savePath2);
        openCVMain.saveImage(cropImage.croppedMat, savePath3);
        openCVMain.saveImage(border, savePath4);

    }
}
