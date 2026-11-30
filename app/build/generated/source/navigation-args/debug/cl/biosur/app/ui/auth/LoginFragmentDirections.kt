package cl.biosur.app.ui.auth

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import cl.biosur.app.R

public class LoginFragmentDirections private constructor() {
  public companion object {
    public fun actionLoginToReports(): NavDirections =
        ActionOnlyNavDirections(R.id.action_login_to_reports)

    public fun actionLoginToDashboard(): NavDirections =
        ActionOnlyNavDirections(R.id.action_login_to_dashboard)
  }
}
