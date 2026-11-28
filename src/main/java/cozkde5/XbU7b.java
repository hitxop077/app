package cozkde5;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Spanned;
import android.text.TextWatcher;
import android.widget.TextView;
import androidx.databinding.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
        void afterTextChanged(Editable editable);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface LNd998w {
        void onTextChanged(CharSequence charSequence, int i10, int i11, int i12);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface RFQ3AA8 {
    }

    public static boolean aXYSYCVY(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence == null) != (charSequence2 == null)) {
            return true;
        }
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        if (length != charSequence2.length()) {
            return true;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (charSequence.charAt(i10) != charSequence2.charAt(i10)) {
                return true;
            }
        }
        return false;
    }

    public static void dUI84(TextView textView, RFQ3AA8 rfq3aa8, LNd998w lNd998w, AAnYcst aAnYcst, GU39Hcg gU39Hcg) {
        MY3jR mY3jR = (rfq3aa8 == null && aAnYcst == null && lNd998w == null && gU39Hcg == null) ? null : new MY3jR(rfq3aa8, lNd998w, gU39Hcg, aAnYcst);
        TextWatcher textWatcher = (TextWatcher) cozkde5.LNd998w.eszJ2B0a(textView, mY3jR, yu1dl5su.MY3jR.textWatcher);
        if (textWatcher != null) {
            textView.removeTextChangedListener(textWatcher);
        }
        if (mY3jR != null) {
            textView.addTextChangedListener(mY3jR);
        }
    }

    public static void eLbhX59K(TextView textView, Drawable drawable) {
        ivfTYNl(drawable);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        textView.setCompoundDrawables(drawable, compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
    }

    public static String eszJ2B0a(TextView textView) {
        return textView.getText().toString();
    }

    public static void ivfTYNl(Drawable drawable) {
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
    }

    public static void osx7Pl0E(TextView textView, CharSequence charSequence) {
        CharSequence text = textView.getText();
        if (charSequence != text) {
            if (charSequence == null && text.length() == 0) {
                return;
            }
            if (charSequence instanceof Spanned) {
                if (charSequence.equals(text)) {
                    return;
                }
            } else if (!aXYSYCVY(charSequence, text)) {
                return;
            }
            textView.setText(charSequence);
        }
    }

    public static void zDWsfFRp(TextView textView, Drawable drawable) {
        ivfTYNl(drawable);
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        textView.setCompoundDrawablesRelative(drawable, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR implements TextWatcher {
        public final /* synthetic */ AAnYcst gmzPK;
        public final /* synthetic */ LNd998w njNibPNp;
        public final /* synthetic */ GU39Hcg vo5p9AUA;

        public MY3jR(RFQ3AA8 rfq3aa8, LNd998w lNd998w, GU39Hcg gU39Hcg, AAnYcst aAnYcst) {
            this.njNibPNp = lNd998w;
            this.vo5p9AUA = gU39Hcg;
            this.gmzPK = aAnYcst;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AAnYcst aAnYcst = this.gmzPK;
            if (aAnYcst != null) {
                aAnYcst.afterTextChanged(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            LNd998w lNd998w = this.njNibPNp;
            if (lNd998w != null) {
                lNd998w.onTextChanged(charSequence, i10, i11, i12);
            }
            GU39Hcg gU39Hcg = this.vo5p9AUA;
            if (gU39Hcg != null) {
                gU39Hcg.onChange();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
