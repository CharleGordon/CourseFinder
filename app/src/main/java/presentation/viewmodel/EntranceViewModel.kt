package presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.util.regex.Pattern

class EntranceViewModel : ViewModel() {

    companion object {
        private val EMAIL_PATTERN = Pattern.compile(
            "[a-zA-Zа-яА-Я]{1,256}" +
                    "@" +
                    "[a-zA-Z][a-zA-Z\\-]{0,64}" +
                    "(" +
                    "\\." +
                    "[a-zA-Z][a-zA-Z\\-]{0,25}" +
                    ")+"
        )
    }

    private val email = MutableLiveData<String>()
    private val buttonStateLiveData = MutableLiveData<Boolean>(false)
    val buttonState: LiveData<Boolean> = buttonStateLiveData

    fun onEmailChanged(email: String) {
        this.email.value = email
        buttonStateLiveData.value = isEmailValid(email)
    }

    private fun isEmailValid(email: String): Boolean {
        return EMAIL_PATTERN.matcher(email).matches()
    }

}