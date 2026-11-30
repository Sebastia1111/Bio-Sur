package cl.biosur.app.ui.employees

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Long
import kotlin.jvm.JvmStatic

public data class EmployeeFormFragmentArgs(
  public val employeeId: Long = -1L,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putLong("employeeId", this.employeeId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("employeeId", this.employeeId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): EmployeeFormFragmentArgs {
      bundle.setClassLoader(EmployeeFormFragmentArgs::class.java.classLoader)
      val __employeeId : Long
      if (bundle.containsKey("employeeId")) {
        __employeeId = bundle.getLong("employeeId")
      } else {
        __employeeId = -1L
      }
      return EmployeeFormFragmentArgs(__employeeId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): EmployeeFormFragmentArgs {
      val __employeeId : Long?
      if (savedStateHandle.contains("employeeId")) {
        __employeeId = savedStateHandle["employeeId"]
        if (__employeeId == null) {
          throw IllegalArgumentException("Argument \"employeeId\" of type long does not support null values")
        }
      } else {
        __employeeId = -1L
      }
      return EmployeeFormFragmentArgs(__employeeId)
    }
  }
}
