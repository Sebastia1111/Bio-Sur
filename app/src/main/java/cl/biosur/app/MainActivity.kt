package cl.biosur.app

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import cl.biosur.app.databinding.ActivityMainBinding
import cl.biosur.app.util.SessionManager
import cl.biosur.app.util.ThemeManager
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ThemeManager.init(this)
        setTheme(R.style.Theme_BIOSUR)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val host = supportFragmentManager
            .findFragmentById(R.id.nav_host) as NavHostFragment
        navController = host.navController

        binding.bottomNav.setupWithNavController(navController)

        navController.addOnDestinationChangedListener { _, destination, _ ->
            // Control de visibilidad de pestañas según el Rol (RBAC)
            val menu = binding.bottomNav.menu
            val role = SessionManager.currentRole()?.uppercase() ?: "SUPERVISOR"
            val isCompanyOrAdmin = role == "COMPANY" || role == "ADMIN"
            val isSupervisor = role == "SUPERVISOR"

            menu.findItem(R.id.companyDashboardFragment)?.isVisible = isCompanyOrAdmin
            menu.findItem(R.id.employeeListFragment)?.isVisible = isCompanyOrAdmin || isSupervisor

            when (destination.id) {
                R.id.loginFragment,
                R.id.reportFormFragment,
                R.id.reportDetailFragment,
                R.id.employeeFormFragment -> {
                    binding.bottomNav.visibility = View.GONE
                }
                else -> {
                    if (!SessionManager.isLoggedIn()) {
                        binding.bottomNav.visibility = View.GONE
                        navController.navigate(R.id.loginFragment)
                    } else {
                        binding.bottomNav.visibility = View.VISIBLE
                    }
                }
            }
        }
    }

    fun logout() {
        lifecycleScope.launch {
            ServiceLocator.authRepository.logout()
            navController.navigate(R.id.loginFragment)
        }
    }
}
