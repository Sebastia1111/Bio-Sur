package cl.biosur.app.ui.report

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import cl.biosur.app.MainActivity
import cl.biosur.app.R
import cl.biosur.app.databinding.FragmentReportListBinding
import cl.biosur.app.util.OfflineManager
import cl.biosur.app.util.SessionManager
import kotlinx.coroutines.launch


class ReportListFragment : Fragment() {

    private var _binding: FragmentReportListBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ReportViewModel by viewModels()
    private lateinit var adapter: ReportAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReportListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val role = SessionManager.currentRole()?.uppercase() ?: "SUPERVISOR"
        val isClient = role == "CLIENTE"

        // El cliente tiene modo solo lectura y no puede crear informes
        binding.addButton.visibility = if (isClient) View.GONE else View.VISIBLE
        binding.btnCreateEmpty.visibility = if (isClient) View.GONE else View.VISIBLE

        binding.toolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_settings -> {
                    findNavController().navigate(R.id.settingsFragment)
                    true
                }
                R.id.action_logout -> {
                    (activity as? MainActivity)?.logout()
                    true
                }
                else -> false
            }
        }

        adapter = ReportAdapter { item ->
            val dir = ReportListFragmentDirections.actionListToDetail(item.report.id)
            findNavController().navigate(dir)
        }
        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter

        binding.addButton.setOnClickListener {
            findNavController().navigate(R.id.action_list_to_form)
        }
        binding.btnCreateEmpty.setOnClickListener {
            findNavController().navigate(R.id.action_list_to_form)
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.reports.collect { list ->
                    adapter.submitList(list)
                    binding.emptyStateContainer.visibility =
                        if (list.isEmpty()) View.VISIBLE else View.GONE
                }
            }
        }

        OfflineManager.isOnline.observe(viewLifecycleOwner) { online ->
            binding.offlineBadge.visibility = if (!online) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
