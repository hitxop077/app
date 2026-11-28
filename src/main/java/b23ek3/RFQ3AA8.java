package b23ek3;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends InputConnectionWrapper {
    public final MY3jR aXYSYCVY;
    public final TextView eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public void aXYSYCVY(EditorInfo editorInfo) {
            if (androidx.emoji2.text.RFQ3AA8.qLLw0g()) {
                androidx.emoji2.text.RFQ3AA8.eLbhX59K().c1pvtY(editorInfo);
            }
        }

        public boolean eszJ2B0a(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
            return androidx.emoji2.text.RFQ3AA8.oZ7qYn(inputConnection, editable, i10, i11, z10);
        }
    }

    public RFQ3AA8(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new MY3jR());
    }

    public final Editable aXYSYCVY() {
        return this.eszJ2B0a.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        return this.aXYSYCVY.eszJ2B0a(this, aXYSYCVY(), i10, i11, false) || super.deleteSurroundingText(i10, i11);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        return this.aXYSYCVY.eszJ2B0a(this, aXYSYCVY(), i10, i11, true) || super.deleteSurroundingTextInCodePoints(i10, i11);
    }

    public RFQ3AA8(TextView textView, InputConnection inputConnection, EditorInfo editorInfo, MY3jR mY3jR) {
        super(inputConnection, false);
        this.eszJ2B0a = textView;
        this.aXYSYCVY = mY3jR;
        mY3jR.aXYSYCVY(editorInfo);
    }
}
