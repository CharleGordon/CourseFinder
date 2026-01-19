package presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.api.CourseInteractor
import com.example.domain.api.FavoriteCoursesInteractor
import com.example.domain.models.Course
import kotlinx.coroutines.launch

class MainFragmentViewModel(
    private val courseInteractor: CourseInteractor,
    private val favoriteCoursesInteractor: FavoriteCoursesInteractor
) : ViewModel() {

    private val coursesList = MutableLiveData<List<Course>?>()
    val courses: LiveData<List<Course>?> = coursesList
    private var origCourses: List<Course> = emptyList()
    private var currentDisplayedCourses: List<Course> = emptyList()
    private var isSorted = false

    fun search() {

        viewModelScope.launch {
            try {
                val foundCourses = courseInteractor.searchCourses()
                val coursesWithFavorites = favoriteCoursesInteractor.updateFavoriteCourseStatus(foundCourses)

                isSorted = false
                origCourses = coursesWithFavorites
                currentDisplayedCourses = origCourses
                coursesList.postValue(currentDisplayedCourses)

            } catch (e: Exception) {
                coursesList.postValue(emptyList())
            }
        }
    }

    fun sortByDescending() {
        val sortedCourses = currentDisplayedCourses.sortedByDescending { it.publishDate }
        isSorted = true
        currentDisplayedCourses = sortedCourses
        coursesList.postValue(currentDisplayedCourses)
    }

    fun onFavoriteClick(course: Course) {

        viewModelScope.launch {
            val newFavoriteStatus = favoriteCoursesInteractor.setFavoriteCourseStatus(course)

            currentDisplayedCourses = currentDisplayedCourses.map { courseInList ->
                if (courseInList.id == course.id) {
                    courseInList.copy(hasLike = newFavoriteStatus)
                } else {
                    courseInList
                }
            }

            if (isSorted) {
                currentDisplayedCourses = currentDisplayedCourses.sortedByDescending { it.publishDate }
            }

            coursesList.postValue(currentDisplayedCourses)
        }
    }

}