package presentation.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.CourseViewBinding
import com.example.domain.models.Course
import com.example.myapplication.R
import java.text.SimpleDateFormat
import java.util.Locale

class CourseViewHolder(
    private val binding: CourseViewBinding,
    private val onFavoriteClickListener: (Course) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    companion object {
        fun create(
            parent: ViewGroup,
            onFavoriteClickListener: (Course) -> Unit
        ): CourseViewHolder {
            val binding = CourseViewBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            return CourseViewHolder(binding, onFavoriteClickListener)
        }
    }

    fun bind(course: Course) {
        val context = binding.root.context
        binding.title.text = course.title
        binding.text.text = course.text
        binding.price.text = context.getString(R.string.price_format, course.price)
        binding.rate.text = course.rate.toString()
        val formatter = SimpleDateFormat("dd MMMM yyyy", Locale("ru"))
        val formattedDate =
            SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(course.startDate)
                ?.let { formatter.format(it) } ?: course.startDate
        binding.startDate.text = formattedDate
        if (course.hasLike) {
            binding.imageButton.setImageResource(R.drawable.favorite_icon_filled_green)
        } else {
            binding.imageButton.setImageResource(R.drawable.favorite_icon)
        }

        binding.imageButton.setOnClickListener {
            onFavoriteClickListener(course)
        }
    }
}