package com.bearblock.visioncameraocr

import androidx.annotation.Keep
import com.facebook.proguard.annotations.DoNotStrip

@Keep
@DoNotStrip
object OcrNativeHelper {
  init {
    System.loadLibrary("VisionCameraOcr")
  }

  external fun hardwareBufferToNv21(pointer: Long, width: Int, height: Int): ByteArray?
}
