package presentation.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.databinding.FragmentMainBinding
import org.koin.androidx.viewmodel.ext.android.viewModel
import presentation.ui.adapters.CourseAdapter
import presentation.viewmodel.MainFragmentViewModel

class MainFragment() : Fragment() {

    private lateinit var binding: FragmentMainBinding
    private lateinit var adapter: CourseAdapter
    private val vm by viewModel<MainFragmentViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = CourseAdapter(mutableListOf()) { favoriteCourse ->
            vm.onFavoriteClick(favoriteCourse)
        }
        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter

        vm.courses.observe(viewLifecycleOwner) { coursesList ->
            if (coursesList != null) {
                adapter.updateCourses(coursesList)
            }
        }

        vm.search()

        binding.addDateLayout.setOnClickListener {
            vm.sortByDescending()
        }
    }

}