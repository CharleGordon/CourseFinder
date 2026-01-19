package presentation.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doOnTextChanged
import com.example.myapplication.R
import com.example.myapplication.databinding.EntranceActivityBinding
import org.koin.androidx.viewmodel.ext.android.viewModel
import presentation.viewmodel.EntranceViewModel
import util.colorizeWord

class EntranceActivity : AppCompatActivity() {

    companion object {
        const val VK_URL = "https://vk.com/"
        const val OK_URL = "https://ok.ru/"
    }

    private val vm by viewModel<EntranceViewModel>()
    private lateinit var binding: EntranceActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = EntranceActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()
        applyWindowInsets()

        binding.noAccountRegistrationText.colorizeWord("Регистрация", R.color.green)

        vm.buttonState.observe(this) { state ->
            binding.entireButton.isEnabled = state
        }

        binding.entireButton.setOnClickListener {
            val entireIntent = Intent(this, MainActivity::class.java)
            startActivity(entireIntent)
        }

        binding.inputEmailText.doOnTextChanged { text, _, _, _ ->
            vm.onEmailChanged(text.toString())
        }

        binding.vkButton.setOnClickListener {
            val vkIntent = Intent(Intent.ACTION_VIEW, Uri.parse(VK_URL))
            startActivity(vkIntent)
        }

        binding.okButton.setOnClickListener {
            val okIntent = Intent(Intent.ACTION_VIEW, Uri.parse(OK_URL))
            startActivity(okIntent)
        }


    }

    private fun applyWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.entranceActivity)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}