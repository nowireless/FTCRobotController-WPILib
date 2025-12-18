#
# wpiutil native support library for Android builds.
#
# This is intentionally minimal: it provides just the native implementations
# required by headers like `wpi/jni_util.h` (used by wpimath JNI code).
#
# It is designed to be consumed via `add_subdirectory(../wpiutil ...)` from
# another module's CMake build (e.g. wpimath).
#

add_library(wpiutiljni SHARED
        # fmtlib implementation (required by wpi/print.h -> fmt::print/vprint)
        src/main/native/thirdparty/fmtlib/src/format.cpp
        src/main/native/thirdparty/fmtlib/src/os.cpp

        # Minimal LLVM/WPILib support sources used by wpi/jni_util.h
        src/main/native/thirdparty/llvm/cpp/llvm/raw_ostream.cpp
        src/main/native/thirdparty/llvm/cpp/llvm/StringExtras.cpp
        src/main/native/thirdparty/llvm/cpp/llvm/ConvertUTF.cpp
        src/main/native/thirdparty/llvm/cpp/llvm/ConvertUTFWrapper.cpp
        src/main/native/thirdparty/llvm/cpp/llvm/SmallVector.cpp
        src/main/native/thirdparty/llvm/cpp/llvm/ErrorHandling.cpp

        # wpiutil implementations referenced by the LLVM support layer
        src/main/native/cpp/fs.cpp
)

target_compile_features(wpiutiljni PUBLIC cxx_std_20)

target_include_directories(wpiutiljni PUBLIC
        ${CMAKE_CURRENT_LIST_DIR}/src/main/native/include
        ${CMAKE_CURRENT_LIST_DIR}/src/main/native/thirdparty/llvm/include
        ${CMAKE_CURRENT_LIST_DIR}/src/main/native/thirdparty/fmtlib/include
)
