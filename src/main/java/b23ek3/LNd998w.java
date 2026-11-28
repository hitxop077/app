package b23ek3;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements InputFilter {
    public androidx.emoji2.text.RFQ3AA8.XbU7b aXYSYCVY;
    public final TextView eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends androidx.emoji2.text.RFQ3AA8.XbU7b {
        public final Reference aXYSYCVY;
        public final Reference eszJ2B0a;

        public MY3jR(TextView textView, LNd998w lNd998w) {
            this.eszJ2B0a = new WeakReference(textView);
            this.aXYSYCVY = new WeakReference(lNd998w);
        }

        @Override // androidx.emoji2.text.RFQ3AA8.XbU7b
        public void aXYSYCVY() {
            CharSequence text;
            CharSequence charSequenceJAM6dcNA;
            super.aXYSYCVY();
            TextView textView = (TextView) this.eszJ2B0a.get();
            if (eLbhX59K(textView, (InputFilter) this.aXYSYCVY.get()) && textView.isAttachedToWindow() && text != (charSequenceJAM6dcNA = androidx.emoji2.text.RFQ3AA8.eLbhX59K().jAM6dcNA((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceJAM6dcNA);
                int selectionEnd = Selection.getSelectionEnd(charSequenceJAM6dcNA);
                textView.setText(charSequenceJAM6dcNA);
                if (charSequenceJAM6dcNA instanceof Spannable) {
                    LNd998w.aXYSYCVY((Spannable) charSequenceJAM6dcNA, selectionStart, selectionEnd);
                }
            }
        }

        public final boolean eLbhX59K(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }
    }

    public LNd998w(TextView textView) {
        this.eszJ2B0a = textView;
    }

    public static void aXYSYCVY(Spannable spannable, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0) {
            Selection.setSelection(spannable, i10, i11);
        } else if (i10 >= 0) {
            Selection.setSelection(spannable, i10);
        } else if (i11 >= 0) {
            Selection.setSelection(spannable, i11);
        }
    }

    public final androidx.emoji2.text.RFQ3AA8.XbU7b eszJ2B0a() {
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = new MY3jR(this.eszJ2B0a, this);
        }
        return this.aXYSYCVY;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (this.eszJ2B0a.isInEditMode()) {
            return charSequence;
        }
        int iDUI84 = androidx.emoji2.text.RFQ3AA8.eLbhX59K().dUI84();
        if (iDUI84 != 0) {
            if (iDUI84 == 1) {
                if ((i13 == 0 && i12 == 0 && spanned.length() == 0 && charSequence == this.eszJ2B0a.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i10 != 0 || i11 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i10, i11);
                }
                return androidx.emoji2.text.RFQ3AA8.eLbhX59K().rtsRj(charSequence, 0, charSequence.length());
            }
            if (iDUI84 != 3) {
                return charSequence;
            }
        }
        androidx.emoji2.text.RFQ3AA8.eLbhX59K().bsO5Vo(eszJ2B0a());
        return charSequence;
    }
}
