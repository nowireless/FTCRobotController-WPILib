// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package edu.wpi.first.util;

import java.io.IOException;

/** Loads a native library at runtime. */
public final class RuntimeLoader {
  /**
   * Returns a load error message given the information in the provided UnsatisfiedLinkError.
   *
   * @param libraryName the name of the library that failed to load.
   * @param ule UnsatisfiedLinkError object.
   * @return A load error message.
   */
  private static String getLoadErrorMessage(String libraryName, UnsatisfiedLinkError ule) {
    // This repo targets Android (FTC) where the upstream WPILib desktop/native
    // extraction machinery (CombinedRuntimeLoader, JVM location probing, etc.)
    // isn't applicable. Keep the message informative but Android-compatible.
    StringBuilder msg = new StringBuilder(512);
    msg.append(libraryName)
        .append(" could not be loaded.\n")
        .append("Last Load Error:\n")
        .append(ule.getMessage())
        .append('\n')
        .append(
            String.format(
                "os.name=%s os.arch=%s java.version=%s\n",
                System.getProperty("os.name", "Unknown"),
                System.getProperty("os.arch", "Unknown"),
                System.getProperty("java.version", "Unknown")));
    if (System.getProperty("os.name").startsWith("Windows")) {
      msg.append(
          "A common cause of this error is using a JVM with an incorrect MSVC runtime.\n"
              + "Ensure you are using the WPILib JVM (The current running JVM is listed above)\n"
              + "See https://wpilib.org/jvmruntime for more information\n");
    }
    return msg.toString();
  }

  /**
   * Loads a native library.
   *
   * @param libraryName the name of the library to load.
   * @throws IOException if the library fails to load
   */
  public static void loadLibrary(String libraryName) throws IOException {
    try {
      System.loadLibrary(libraryName);
    } catch (UnsatisfiedLinkError ule) {
      throw new IOException(getLoadErrorMessage(libraryName, ule));
    }
  }

  private RuntimeLoader() {
    throw new IllegalStateException("This class shouldn't be instantiated");
  }
}
