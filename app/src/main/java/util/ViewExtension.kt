package util

import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import androidx.annotation.ColorRes
import androidx.core.content.ContextCompat
import com.google.android.material.textview.MaterialTextView

fun MaterialTextView.colorizeWord(word: String, @ColorRes colorRes: Int) {
    val fullText = this.text.toString()
    val spannable = SpannableString(fullText)
    val startIndex = fullText.indexOf(word)

    if (startIndex == -1) return

    val color = ContextCompat.getColor(this.context, colorRes)
    spannable.setSpan(
        ForegroundColorSpan(color),
        startIndex,
        startIndex + word.length,
        SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE
    )
    this.text = spannable
}