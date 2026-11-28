package androidx.compose.ui.text.input;

import android.view.inputmethod.ExtractedText;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XR9Xco {
    public static final ExtractedText eszJ2B0a(CWlPQz9u cWlPQz9u) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = cWlPQz9u.oZ7qYn();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = cWlPQz9u.oZ7qYn().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = androidx.compose.ui.text.Kuh1mAB7.q1ORKN(cWlPQz9u.dUI84());
        extractedText.selectionEnd = androidx.compose.ui.text.Kuh1mAB7.qLLw0g(cWlPQz9u.dUI84());
        extractedText.flags = !StringsKt.contains$default((CharSequence) cWlPQz9u.oZ7qYn(), '\n', false, 2, (Object) null) ? 1 : 0;
        return extractedText;
    }
}
