package presentation.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.databinding.FragmentFavoriteBinding
import org.koin.androidx.viewmodel.ext.android.viewModel
import presentation.ui.adapters.CourseAdapter
import presentation.viewmodel.FavoriteFragmentViewModel

class FavoriteFragment : Fragment() {

    private lateinit var binding: FragmentFavoriteBinding
    private lateinit var adapter: CourseAdapter
    private val vm by viewModel<FavoriteFragmentViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentFavoriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = CourseAdapter(mutableListOf()) { favoriteCourse ->
            vm.onFavoriteClick(favoriteCourse)
        }
        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter

        vm.favoriteCourses.observe(viewLifecycleOwner) { courses ->
            if (courses != null) {
                adapter.updateCourses(courses)
            }

        }
    }

    override fun onResume() {
        super.onResume()
        vm.loadFavoriteCourses()
    }

}