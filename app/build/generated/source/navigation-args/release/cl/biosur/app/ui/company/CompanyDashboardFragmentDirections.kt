package cl.biosur.app.ui.company

import android.os.Bundle
import androidx.navigation.NavDirections
import cl.biosur.app.R
import kotlin.Int
import kotlin.Long

public class CompanyDashboardFragmentDirections private constructor() {
  private data class ActionDashboardToReportDetail(
    public val reportId: Long,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_dashboard_to_report_detail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("reportId", this.reportId)
        return result
      }
  }

  public companion object {
    public fun actionDashboardToReportDetail(reportId: Long): NavDirections =
        ActionDashboardToReportDetail(reportId)
  }
}
