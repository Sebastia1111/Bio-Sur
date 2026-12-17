package cl.biosur.app.ui.report.steps

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import cl.biosur.app.databinding.StepReportCommentsBinding
import cl.biosur.app.ui.report.MediaAdapter
import cl.biosur.app.ui.report.ReportViewModel
import kotlinx.coroutines.launch


class StepCommentsFragment : Fragment() {

    private var _binding: StepReportCommentsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ReportViewModel by activityViewModels()
    private lateinit var mediaAdapter: MediaAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = StepReportCommentsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.commentsInput.setText(viewModel.comments)
        binding.commentsInput.doAfterTextChanged {
            viewModel.comments = it?.toString().orEmpty()
        }

        mediaAdapter = MediaAdapter { media -> viewModel.removeMedia(media) }
        binding.commentsMediaRecycler.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.commentsMediaRecycler.adapter = mediaAdapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.draftMedia.collect { list ->
                    mediaAdapter.submitList(list)
                    binding.tvNoMedia.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
                }
            }
        }
    }

    override fun onDestroyView() {
        viewModel.comments = binding.commentsInput.text.toString()
        super.onDestroyView()
        _binding = null
    }
}
