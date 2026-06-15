package opencv;

import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;

public class OpenCVMain {

    protected org.opencv.core.Mat loadImage(Path image) {
        return Imgcodecs.imread(
                image.toAbsolutePath().toString()
        );
    }

    protected void saveImage(Mat mat, Path path) {
        Imgcodecs.imwrite(
                path.toAbsolutePath().toString(), mat
        );
    }


    protected Mat toGreyScale(Mat original) {
        Mat greyscale = new Mat();
        Imgproc.cvtColor(original, greyscale, Imgproc.COLOR_RGB2GRAY);
        return greyscale;
    }

    //expects a scaling ratio (e.g., 0.5 for half size, 2.0 for double size)
    protected Mat resize(Mat orginal, double ratio) {
        Mat resized = new Mat();
        Imgproc.resize(
                orginal,
                resized,
                new Size(),
                ratio,
                ratio,
                Imgproc.INTER_LINEAR
        );
        return resized;
    }

    protected CropResult centerCrop(Mat original, int cropSize) {
        int centerX = original.cols() / 2;
        int centerY = original.rows() / 2;
        int startX = centerX - (cropSize / 2);
        int startY = centerY - (cropSize / 2);
        startX = Math.max(0, startX);
        startY = Math.max(0, startY);
        int cropWidth = Math.min(cropSize, original.cols() - startX);
        int cropHeight = Math.min(cropSize, original.rows() - startY);
        Rect r = new Rect(startX, startY, cropWidth, cropHeight);
        Mat cropped = new Mat(original, r);
        return new CropResult(cropped, r);
    }


    // transform a byte[]/java.io.InputStream to an org.opencv.core.Mat
    protected Mat fromStream(InputStream is) throws IOException {
        final byte[] bytes = is.readAllBytes();
        return Imgcodecs.imdecode(
                new MatOfByte(bytes),
                Imgcodecs.IMREAD_UNCHANGED
        );
    }

    // transform an image matrix to a byte[]
    protected InputStream toStream(Mat mat) {
        MatOfByte output = new MatOfByte();
        Imgcodecs.imencode(".jpg", mat, output);
        return new ByteArrayInputStream(output.toArray());
    }

    // draw the boundaries of an object
    protected Mat drawRectangleWithText(Mat original, Rect rectangle, Scalar color, String text) {
        final double fontScale = 0.9d;
        final int fontThickness = 3;
        final int rectangleThickness = 3;
        final int font = Imgproc.FONT_HERSHEY_SIMPLEX;

        Mat destination = original.clone();

        final Size textSize = Imgproc.getTextSize(text, font, fontScale, fontThickness, null);

        if (textSize.width > rectangle.width) {
            rectangle.width = (int) textSize.width;
        }
        Imgproc.rectangle(destination, rectangle, color, rectangleThickness);
        Imgproc.putText(destination, text, new Point(rectangle.x, rectangle.y - 10),
                font, fontScale, color, fontThickness);
        return destination;
    }


}
