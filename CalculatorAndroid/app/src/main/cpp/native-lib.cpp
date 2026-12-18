#include <jni.h>

// These native C++ functions implement the four operations
// from the user's Mathematicalcalculation.cpp program.

extern "C" JNIEXPORT jdouble JNICALL
Java_com_example_smartcalculator_MainActivity_addNumbers(
        JNIEnv*, jobject, jdouble a, jdouble b) {
    return a + b;
}

extern "C" JNIEXPORT jdouble JNICALL
Java_com_example_smartcalculator_MainActivity_subtractNumbers(
        JNIEnv*, jobject, jdouble a, jdouble b) {
    return a - b;
}

extern "C" JNIEXPORT jdouble JNICALL
Java_com_example_smartcalculator_MainActivity_multiplyNumbers(
        JNIEnv*, jobject, jdouble a, jdouble b) {
    return a * b;
}

extern "C" JNIEXPORT jdouble JNICALL
Java_com_example_smartcalculator_MainActivity_divideNumbers(
        JNIEnv*, jobject, jdouble a, jdouble b) {
    return a / b;
}
