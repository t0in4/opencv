jar tf /home/codecraftman/.m2/repository/org/openpnp/opencv/4.9.0-0/opencv-4.9.0-0.jar | grep ".so"
The library inside opencv-4.9.0-0.jar is typically named opencv_java490. Verify by opening the JAR:
Use the exact name found (without lib prefix and .so suffix) in System.loadLibrary().