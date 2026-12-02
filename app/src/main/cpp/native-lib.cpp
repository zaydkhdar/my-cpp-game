#include <jni.h>
#include <string>

extern "C" JNIEXPORT jstring JNICALL
Java_com_example_cppgame_MainActivity_getGameString(JNIEnv* env, jobject /* this */) {
    std::string hello = "NETRUNNER OS v1.0\n";
    hello += "CONNECTION ESTABLISHED.\n\n";
    hello += "C++ engine running at native speed.\n";
    hello += "We are in.";
    return env->NewStringUTF(hello.c_str());
}
