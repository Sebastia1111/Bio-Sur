package cl.biosur.app.ui.report

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Long
import kotlin.jvm.JvmStatic

public data class ReportFormFragmentArgs(
  public val reportId: Long = -1L,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putLong("reportId", this.reportId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("reportId", this.reportId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): ReportFormFragmentArgs {
      bundle.setClassLoader(ReportFormFragmentArgs::class.java.classLoader)
      val __reportId : Long
      if (bundle.containsKey("reportId")) {
        __reportId = bundle.getLong("reportId")
      } else {
        __reportId = -1L
      }
      return ReportFormFragmentArgs(__reportId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): ReportFormFragmentArgs {
      val __reportId : Long?
      if (savedStateHandle.contains("reportId")) {
        __reportId = savedStateHandle["reportId"]
        if (__reportId == null) {
          throw IllegalArgumentException("Argument \"reportId\" of type long does not support null values")
        }
      } else {
        __reportId = -1L
      }
      return ReportFormFragmentArgs(__reportId)
    }
  }
}
