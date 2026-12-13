package id.ac.unsia.infokampus.presentation.dashboard.announcements

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.annotation.StringRes
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import id.ac.unsia.infokampus.R
import id.ac.unsia.infokampus.databinding.ItemAnnouncementBinding
import id.ac.unsia.infokampus.domain.model.Announcement
import id.ac.unsia.infokampus.domain.model.AnnouncementCategory
import java.time.format.DateTimeFormatter
import java.util.Locale

class AnnouncementAdapter : ListAdapter<Announcement, AnnouncementAdapter.ViewHolder>(DIFF) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(ItemAnnouncementBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(getItem(position))

    class ViewHolder(private val binding: ItemAnnouncementBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(announcement: Announcement) {
            binding.textCategory.setText(announcement.category.labelRes)
            binding.textDate.text = DATE_FORMAT.format(announcement.publishedOn)
            binding.textTitle.text = announcement.title
            binding.textContent.text = announcement.content
        }
    }

    private companion object {
        val DATE_FORMAT: DateTimeFormatter =
            DateTimeFormatter.ofPattern("d MMM yyyy", Locale.forLanguageTag("id-ID"))

        val DIFF = object : DiffUtil.ItemCallback<Announcement>() {
            override fun areItemsTheSame(oldItem: Announcement, newItem: Announcement) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Announcement, newItem: Announcement) = oldItem == newItem
        }
    }
}

@get:StringRes
val AnnouncementCategory.labelRes: Int
    get() = when (this) {
        AnnouncementCategory.ACADEMIC -> R.string.category_academic
        AnnouncementCategory.EVENT -> R.string.category_event
        AnnouncementCategory.FINANCE -> R.string.category_finance
    }
