package b23ek3;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 implements TextWatcher {
    public androidx.emoji2.text.RFQ3AA8.XbU7b gmzPK;
    public final EditText njNibPNp;
    public final boolean vo5p9AUA;
    public int zYD7SXW6 = IntCompanionObject.MAX_VALUE;
    public int xINpNt2d = 0;
    public boolean fdmP9GD = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends androidx.emoji2.text.RFQ3AA8.XbU7b {
        public final Reference eszJ2B0a;

        public MY3jR(EditText editText) {
            this.eszJ2B0a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.RFQ3AA8.XbU7b
        public void aXYSYCVY() {
            super.aXYSYCVY();
            W7Cnq5.eLbhX59K((EditText) this.eszJ2B0a.get(), 1);
        }
    }

    public W7Cnq5(EditText editText, boolean z10) {
        this.njNibPNp = editText;
        this.vo5p9AUA = z10;
    }

    public static void eLbhX59K(EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.RFQ3AA8.eLbhX59K().jAM6dcNA(editableText);
            LNd998w.aXYSYCVY(editableText, selectionStart, selectionEnd);
        }
    }

    public boolean aXYSYCVY() {
        return this.fdmP9GD;
    }

    public final androidx.emoji2.text.RFQ3AA8.XbU7b eszJ2B0a() {
        if (this.gmzPK == null) {
            this.gmzPK = new MY3jR(this.njNibPNp);
        }
        return this.gmzPK;
    }

    public final boolean ivfTYNl() {
        if (this.fdmP9GD) {
            return (this.vo5p9AUA || androidx.emoji2.text.RFQ3AA8.qLLw0g()) ? false : true;
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.njNibPNp.isInEditMode() || ivfTYNl() || i11 > i12 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iDUI84 = androidx.emoji2.text.RFQ3AA8.eLbhX59K().dUI84();
        if (iDUI84 != 0) {
            if (iDUI84 == 1) {
                androidx.emoji2.text.RFQ3AA8.eLbhX59K().n84TFkA9((Spannable) charSequence, i10, i10 + i12, this.zYD7SXW6, this.xINpNt2d);
                return;
            } else if (iDUI84 != 3) {
                return;
            }
        }
        androidx.emoji2.text.RFQ3AA8.eLbhX59K().bsO5Vo(eszJ2B0a());
    }

    public void zDWsfFRp(boolean z10) {
        if (this.fdmP9GD != z10) {
            if (this.gmzPK != null) {
                androidx.emoji2.text.RFQ3AA8.eLbhX59K().sMxPLer(this.gmzPK);
            }
            this.fdmP9GD = z10;
            if (z10) {
                eLbhX59K(this.njNibPNp, androidx.emoji2.text.RFQ3AA8.eLbhX59K().dUI84());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
