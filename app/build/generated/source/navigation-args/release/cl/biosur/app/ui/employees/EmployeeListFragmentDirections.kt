package cl.biosur.app.ui.employees

import android.os.Bundle
import androidx.navigation.NavDirections
import cl.biosur.app.R
import kotlin.Int
import kotlin.Long

public class EmployeeListFragmentDirections private constructor() {
  private data class ActionListToEmployeeForm(
    public val employeeId: Long = -1L,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_list_to_employee_form

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("employeeId", this.employeeId)
        return result
      }
  }

  public companion object {
    public fun actionListToEmployeeForm(employeeId: Long = -1L): NavDirections =
        ActionListToEmployeeForm(employeeId)
  }
}
