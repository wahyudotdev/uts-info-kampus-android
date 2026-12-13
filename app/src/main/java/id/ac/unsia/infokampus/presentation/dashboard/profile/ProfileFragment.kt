package id.ac.unsia.infokampus.presentation.dashboard.profile

import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import id.ac.unsia.infokampus.R
import id.ac.unsia.infokampus.databinding.FragmentProfileBinding
import id.ac.unsia.infokampus.databinding.ItemAccessRowBinding
import id.ac.unsia.infokampus.domain.model.Feature
import id.ac.unsia.infokampus.domain.model.Session
import id.ac.unsia.infokampus.presentation.common.bindAccessBadge
import id.ac.unsia.infokampus.presentation.common.collectWhenStarted
import id.ac.unsia.infokampus.presentation.common.labelRes
import id.ac.unsia.infokampus.presentation.common.ui
import id.ac.unsia.infokampus.presentation.dashboard.DashboardUiState
import id.ac.unsia.infokampus.presentation.dashboard.DashboardViewModel

/** Menu 3: the signed-in account and which features its role can open. */
class ProfileFragment : Fragment(R.layout.fragment_profile) {

    private var binding: FragmentProfileBinding? = null
    private val viewModel: DashboardViewModel by activityViewModels { DashboardViewModel.Factory }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding = FragmentProfileBinding.bind(view)
        viewLifecycleOwner.collectWhenStarted(viewModel.uiState, ::render)
    }

    private fun render(state: DashboardUiState) {
        val binding = binding ?: return
        val session = state.session ?: return

        binding.textFullName.text = session.user.fullName
        binding.textUsername.text = getString(R.string.profile_username, session.user.username)
        binding.textRole.setText(session.role.labelRes)
        binding.textAccessBadge.bindAccessBadge(session.role)
        binding.textAccessSummary.text = getString(
            R.string.profile_access_summary,
            Feature.entries.count(session::canAccess),
            Feature.entries.size,
        )
        bindAccessList(session)
    }

    private fun bindAccessList(session: Session) {
        val container = binding?.layoutAccessList ?: return
        container.removeAllViews()
        Feature.entries.forEach { feature ->
            val row = ItemAccessRowBinding.inflate(layoutInflater, container, true)
            val allowed = session.canAccess(feature)
            val ui = feature.ui
            row.imageIcon.setImageResource(ui.iconRes)
            row.textTitle.setText(ui.titleRes)
            row.imageStatus.setImageResource(if (allowed) R.drawable.ic_check_circle else R.drawable.ic_lock)
            row.imageStatus.setColorFilter(
                ContextCompat.getColor(requireContext(), if (allowed) R.color.ink else R.color.ink_muted),
            )
            row.imageStatus.contentDescription = getString(
                if (allowed) R.string.content_description_allowed else R.string.content_description_locked,
            )
            row.root.alpha = if (allowed) 1f else 0.55f
        }
    }

    override fun onDestroyView() {
        binding = null
        super.onDestroyView()
    }
}
