package opencv;

import org.opencv.core.Mat;
import org.opencv.core.MatOfByte;
import org.opencv.core.Size;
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


}
