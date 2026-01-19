package presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.api.FavoriteCoursesInteractor
import com.example.domain.models.Course
import kotlinx.coroutines.launch

class FavoriteFragmentViewModel(
    private val favoriteCoursesInteractor: FavoriteCoursesInteractor
) : ViewModel() {

    private val favoriteCoursesLiveData = MutableLiveData<List<Course>>()
    val favoriteCourses: LiveData<List<Course>> = favoriteCoursesLiveData
    private var origFavoriteList: List<Course> = emptyList()

    fun loadFavoriteCourses() {

        viewModelScope.launch {
            val favorites = favoriteCoursesInteractor.getFavoriteCourses()
            origFavoriteList = favorites
            favoriteCoursesLiveData.postValue(origFavoriteList)
        }
    }

    fun onFavoriteClick(course: Course) {

        viewModelScope.launch {
            favoriteCoursesInteractor.setFavoriteCourseStatus(course)

            val updatedFavorites = origFavoriteList.filterNot { it.id == course.id }
            origFavoriteList = updatedFavorites
            favoriteCoursesLiveData.postValue(origFavoriteList)
        }
    }
}