package id.ac.unsia.infokampus.presentation.dashboard.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.snackbar.Snackbar
import id.ac.unsia.infokampus.R
import id.ac.unsia.infokampus.databinding.FragmentHomeBinding
import id.ac.unsia.infokampus.domain.model.Feature
import id.ac.unsia.infokampus.domain.model.Role
import id.ac.unsia.infokampus.presentation.common.bindAccessBadge
import id.ac.unsia.infokampus.presentation.common.collectWhenStarted
import id.ac.unsia.infokampus.presentation.common.iconRes
import id.ac.unsia.infokampus.presentation.common.labelRes
import id.ac.unsia.infokampus.presentation.common.ui
import id.ac.unsia.infokampus.presentation.dashboard.DashboardTab
import id.ac.unsia.infokampus.presentation.dashboard.DashboardUiState
import id.ac.unsia.infokampus.presentation.dashboard.DashboardViewModel
import id.ac.unsia.infokampus.presentation.dashboard.tab

/** Menu 1: greeting, status, and the feature grid allowed for the signed-in role. */
class HomeFragment : Fragment(R.layout.fragment_home) {

    private var binding: FragmentHomeBinding? = null
    private val viewModel: DashboardViewModel by activityViewModels { DashboardViewModel.Factory }
    private val featureAdapter = FeatureAdapter(::onFeatureClick)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentHomeBinding.bind(view).also { binding = it }
        binding.recyclerFeatures.layoutManager = GridLayoutManager(requireContext(), GRID_COLUMNS)
        binding.recyclerFeatures.adapter = featureAdapter

        viewLifecycleOwner.collectWhenStarted(viewModel.uiState, ::render)
    }

    private fun render(state: DashboardUiState) {
        val binding = binding ?: return
        val session = state.session ?: return
        val role = session.role

        binding.textFullName.text = session.user.fullName
        binding.textRole.setText(role.labelRes)
        binding.imageRole.setImageResource(role.iconRes)
        binding.textAccessBadge.bindAccessBadge(role)

        val isAdmin = role == Role.ADMIN
        binding.textAccessInfo.setText(if (isAdmin) R.string.home_access_admin else R.string.home_access_user)
        binding.textNoteTitle.setText(if (isAdmin) R.string.home_note_admin_title else R.string.home_note_user_title)
        binding.textNoteBody.setText(if (isAdmin) R.string.home_note_admin_body else R.string.home_note_user_body)

        featureAdapter.submitList(state.features)
    }

    private fun onFeatureClick(feature: Feature) {
        when (val tab = feature.tab) {
            DashboardTab.HOME -> binding?.scrollHome?.smoothScrollTo(0, 0)
            null -> {
                val ui = feature.ui
                val message = getString(R.string.feature_opened, getString(ui.titleRes), getString(ui.descriptionRes))
                Snackbar.make(requireView(), message, Snackbar.LENGTH_SHORT).show()
            }
            else -> viewModel.selectTab(tab)
        }
    }

    override fun onDestroyView() {
        binding = null
        super.onDestroyView()
    }

    private companion object {
        const val GRID_COLUMNS = 3
    }
}
