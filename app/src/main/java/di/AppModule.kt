package di

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import presentation.viewmodel.EntranceViewModel
import presentation.viewmodel.FavoriteFragmentViewModel
import presentation.viewmodel.MainFragmentViewModel

val appModule = module {

    viewModel<EntranceViewModel> {
        EntranceViewModel()
    }

    viewModel<MainFragmentViewModel> {
        MainFragmentViewModel(courseInteractor = get(), favoriteCoursesInteractor = get())
    }

    viewModel<FavoriteFragmentViewModel> {
        FavoriteFragmentViewModel(favoriteCoursesInteractor = get())
    }

}