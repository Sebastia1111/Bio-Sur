package cl.biosur.app.ui.report

import android.os.Bundle
import androidx.navigation.NavDirections
import cl.biosur.app.R
import kotlin.Int
import kotlin.Long

public class ReportListFragmentDirections private constructor() {
  private data class ActionListToForm(
    public val reportId: Long = -1L,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_list_to_form

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("reportId", this.reportId)
        return result
      }
  }

  private data class ActionListToDetail(
    public val reportId: Long,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_list_to_detail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("reportId", this.reportId)
        return result
      }
  }

  public companion object {
    public fun actionListToForm(reportId: Long = -1L): NavDirections = ActionListToForm(reportId)

    public fun actionListToDetail(reportId: Long): NavDirections = ActionListToDetail(reportId)
  }
}
