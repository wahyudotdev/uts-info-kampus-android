package id.ac.unsia.infokampus.presentation.dashboard.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import id.ac.unsia.infokampus.databinding.ItemFeatureBinding
import id.ac.unsia.infokampus.domain.model.Feature
import id.ac.unsia.infokampus.presentation.common.ui

class FeatureAdapter(
    private val onFeatureClick: (Feature) -> Unit,
) : ListAdapter<Feature, FeatureAdapter.ViewHolder>(DIFF) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(ItemFeatureBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(getItem(position))

    inner class ViewHolder(private val binding: ItemFeatureBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(feature: Feature) {
            val ui = feature.ui
            binding.imageIcon.setImageResource(ui.iconRes)
            binding.textTitle.setText(ui.titleRes)
            binding.textDescription.setText(ui.descriptionRes)
            binding.root.setOnClickListener { onFeatureClick(feature) }
        }
    }

    private companion object {
        val DIFF = object : DiffUtil.ItemCallback<Feature>() {
            override fun areItemsTheSame(oldItem: Feature, newItem: Feature) = oldItem == newItem
            override fun areContentsTheSame(oldItem: Feature, newItem: Feature) = oldItem == newItem
        }
    }
}
