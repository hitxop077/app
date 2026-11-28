package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg {
    public final b23ek3.MY3jR aXYSYCVY;
    public final EditText eszJ2B0a;

    public GU39Hcg(EditText editText) {
        this.eszJ2B0a = editText;
        this.aXYSYCVY = new b23ek3.MY3jR(editText, false);
    }

    public boolean aXYSYCVY(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    public boolean eLbhX59K() {
        return this.aXYSYCVY.aXYSYCVY();
    }

    public KeyListener eszJ2B0a(KeyListener keyListener) {
        return aXYSYCVY(keyListener) ? this.aXYSYCVY.eszJ2B0a(keyListener) : keyListener;
    }

    public InputConnection ivfTYNl(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.aXYSYCVY.eLbhX59K(inputConnection, editorInfo);
    }

    public void osx7Pl0E(boolean z10) {
        this.aXYSYCVY.zDWsfFRp(z10);
    }

    public void zDWsfFRp(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.eszJ2B0a.getContext().obtainStyledAttributes(attributeSet, phbrmr.JQAVH.AppCompatTextView, i10, 0);
        try {
            int i11 = phbrmr.JQAVH.AppCompatTextView_emojiCompatEnabled;
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(i11) ? typedArrayObtainStyledAttributes.getBoolean(i11, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            osx7Pl0E(z10);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }
}
