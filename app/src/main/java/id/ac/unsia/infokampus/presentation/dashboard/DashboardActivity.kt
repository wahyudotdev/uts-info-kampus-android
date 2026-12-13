package id.ac.unsia.infokampus.presentation.dashboard

import android.content.Context
import android.content.Intent
import android.os.Bundle
import id.ac.unsia.infokampus.presentation.common.enableLightEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import id.ac.unsia.infokampus.R
import id.ac.unsia.infokampus.databinding.ActivityDashboardBinding
import id.ac.unsia.infokampus.presentation.auth.login.LoginActivity
import id.ac.unsia.infokampus.presentation.common.applySystemBarsPadding
import id.ac.unsia.infokampus.presentation.common.collectWhenStarted

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private val viewModel: DashboardViewModel by viewModels { DashboardViewModel.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableLightEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.topBar.applySystemBarsPadding(top = true, bottom = false)

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            DashboardTab.fromMenuItem(item.itemId)?.let(viewModel::selectTab)
            true
        }
        binding.buttonLogout.setOnClickListener { confirmLogout() }

        collectWhenStarted(viewModel.uiState) { state -> showTab(state.selectedTab) }
        collectWhenStarted(viewModel.events) { event ->
            when (event) {
                DashboardEvent.NavigateToLogin -> {
                    startActivity(LoginActivity.newIntent(this))
                    finish()
                }
            }
        }
    }

    /** Keeps one instance per tab and only shows/hides them, so each tab keeps its scroll state. */
    private fun showTab(tab: DashboardTab) {
        binding.textTitle.setText(tab.titleRes)
        if (binding.bottomNavigation.selectedItemId != tab.menuItemId) {
            binding.bottomNavigation.selectedItemId = tab.menuItemId
        }

        val tag = tab.name
        val fragments = supportFragmentManager
        val current = fragments.findFragmentByTag(tag)

        fragments.commit {
            setReorderingAllowed(true)
            fragments.fragments.filter { it.tag != tag }.forEach(::hide)
            if (current == null) add(R.id.fragment_container, tab.createFragment(), tag) else show(current)
        }
    }

    private fun confirmLogout() {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.logout_confirm_title)
            .setMessage(R.string.logout_confirm_message)
            .setNegativeButton(R.string.action_cancel, null)
            .setPositiveButton(R.string.action_logout) { _, _ -> viewModel.onLogoutConfirmed() }
            .show()
    }

    companion object {
        fun newIntent(context: Context) = Intent(context, DashboardActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
    }
}
