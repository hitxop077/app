package p619u8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import p498q8.GU39Hcg;
import p498q8.W7Cnq5;
import qxqs40.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR implements qxqs40.MY3jR {
    public final Lx1jI fdmP9GD;
    public final AppCompatTextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final AppCompatTextView vo5p9AUA;
    public final TextInputLayout xINpNt2d;
    public final TextInputEditText zYD7SXW6;

    public MY3jR(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, TextInputEditText textInputEditText, TextInputLayout textInputLayout, Lx1jI lx1jI) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = appCompatTextView;
        this.gmzPK = appCompatTextView2;
        this.zYD7SXW6 = textInputEditText;
        this.xINpNt2d = textInputLayout;
        this.fdmP9GD = lx1jI;
    }

    public static MY3jR eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static MY3jR eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = W7Cnq5.bt_proceed;
        AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatTextView != null) {
            i10 = W7Cnq5.enterNumberHeading;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatTextView2 != null) {
                i10 = W7Cnq5.et_mobile;
                TextInputEditText textInputEditText = (TextInputEditText) AAnYcst.eszJ2B0a(view, i10);
                if (textInputEditText != null) {
                    i10 = W7Cnq5.etMobileLayout;
                    TextInputLayout textInputLayout = (TextInputLayout) AAnYcst.eszJ2B0a(view, i10);
                    if (textInputLayout != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = W7Cnq5.toolbar))) != null) {
                        return new MY3jR((ConstraintLayout) view, appCompatTextView, appCompatTextView2, textInputEditText, textInputLayout, Lx1jI.eszJ2B0a(viewEszJ2B0a));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static MY3jR zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(GU39Hcg.activity_enter_mobile, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
