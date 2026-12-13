package id.ac.unsia.infokampus.presentation.dashboard.announcements

import android.content.DialogInterface
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import id.ac.unsia.infokampus.R
import id.ac.unsia.infokampus.databinding.DialogNewAnnouncementBinding
import id.ac.unsia.infokampus.databinding.FragmentAnnouncementsBinding
import id.ac.unsia.infokampus.domain.model.AnnouncementCategory
import id.ac.unsia.infokampus.presentation.common.collectWhenStarted

/** Menu 2: campus announcements. Admin can publish new ones, User can only read. */
class AnnouncementsFragment : Fragment(R.layout.fragment_announcements) {

    private var binding: FragmentAnnouncementsBinding? = null
    private var dialog: AlertDialog? = null
    private var dialogBinding: DialogNewAnnouncementBinding? = null
    private val viewModel: AnnouncementsViewModel by viewModels { AnnouncementsViewModel.Factory }
    private val adapter = AnnouncementAdapter()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentAnnouncementsBinding.bind(view).also { binding = it }
        binding.recyclerAnnouncements.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerAnnouncements.adapter = adapter
        binding.buttonNewAnnouncement.setOnClickListener { showNewAnnouncementDialog() }

        viewLifecycleOwner.collectWhenStarted(viewModel.uiState, ::render)
        viewLifecycleOwner.collectWhenStarted(viewModel.events, ::handleEvent)
    }

    private fun render(state: AnnouncementsUiState) {
        val binding = binding ?: return
        binding.textCount.text = getString(R.string.announcement_count, state.announcements.size)
        binding.buttonNewAnnouncement.isVisible = state.canPublish
        binding.layoutReadOnlyNote.isVisible = !state.canPublish
        val addedOnTop = adapter.currentList.isNotEmpty() && state.announcements.size > adapter.itemCount
        adapter.submitList(state.announcements) {
            if (addedOnTop) binding.recyclerAnnouncements.scrollToPosition(0)
        }
    }

    private fun handleEvent(event: AnnouncementsEvent) {
        when (event) {
            AnnouncementsEvent.Published -> {
                dialog?.dismiss()
                Snackbar.make(requireView(), R.string.announcement_published, Snackbar.LENGTH_SHORT).show()
            }
            AnnouncementsEvent.InvalidInput -> dialogBinding?.let { form ->
                val error = getString(R.string.announcement_invalid)
                form.layoutTitle.error = if (form.inputTitle.text.isNullOrBlank()) error else null
                form.layoutContent.error = if (form.inputContent.text.isNullOrBlank()) error else null
            }
        }
    }

    private fun showNewAnnouncementDialog() {
        val form = DialogNewAnnouncementBinding.inflate(layoutInflater).also { dialogBinding = it }
        dialog = MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.announcement_dialog_title)
            .setView(form.root)
            .setNegativeButton(R.string.action_cancel, null)
            .setPositiveButton(R.string.action_publish, null)
            .setOnDismissListener { dialog = null; dialogBinding = null }
            .show()
            .apply {
                // Replace the default click so the dialog stays open when the input is invalid.
                getButton(DialogInterface.BUTTON_POSITIVE).setOnClickListener {
                    viewModel.publish(
                        title = form.inputTitle.text?.toString().orEmpty(),
                        content = form.inputContent.text?.toString().orEmpty(),
                        category = form.selectedCategory(),
                    )
                }
            }
    }

    private fun DialogNewAnnouncementBinding.selectedCategory(): AnnouncementCategory =
        when (chipGroupCategory.checkedChipId) {
            R.id.chip_event -> AnnouncementCategory.EVENT
            R.id.chip_finance -> AnnouncementCategory.FINANCE
            else -> AnnouncementCategory.ACADEMIC
        }

    override fun onDestroyView() {
        dialog?.dismiss()
        binding = null
        super.onDestroyView()
    }
}
