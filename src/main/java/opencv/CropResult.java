package opencv;

import org.opencv.core.Mat;
import org.opencv.core.Rect;

public class CropResult {
    Mat croppedMat;
    Rect rect;

    CropResult(Mat croppedMat, Rect rect) {
        this.croppedMat = croppedMat;
        this.rect = rect;
    }
}
