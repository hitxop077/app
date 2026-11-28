package p385mg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.textfield.TextInputLayout;
import net.one97.paytm.oauth.view.PasswordStrengthLayout;
import p261ig.Gyx10a;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class VI3TfJlk implements MY3jR {
    public final LottieAnimationView dNE3s;
    public final PasswordStrengthLayout fdmP9GD;
    public final CheckBox gmzPK;
    public final TextInputLayout i2VlO;
    public final ScrollView njNibPNp;
    public final AppCompatTextView pz7TsV;
    public final AppCompatTextView vo5p9AUA;
    public final AppCompatTextView vskcqLTQ;
    public final AppCompatEditText xINpNt2d;
    public final AppCompatEditText zYD7SXW6;
    public final TextInputLayout zigsCJW;

    public VI3TfJlk(ScrollView scrollView, AppCompatTextView appCompatTextView, CheckBox checkBox, AppCompatEditText appCompatEditText, AppCompatEditText appCompatEditText2, PasswordStrengthLayout passwordStrengthLayout, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, LottieAnimationView lottieAnimationView, TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        this.njNibPNp = scrollView;
        this.vo5p9AUA = appCompatTextView;
        this.gmzPK = checkBox;
        this.zYD7SXW6 = appCompatEditText;
        this.xINpNt2d = appCompatEditText2;
        this.fdmP9GD = passwordStrengthLayout;
        this.vskcqLTQ = appCompatTextView2;
        this.pz7TsV = appCompatTextView3;
        this.dNE3s = lottieAnimationView;
        this.i2VlO = textInputLayout;
        this.zigsCJW = textInputLayout2;
    }

    public static VI3TfJlk eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Gyx10a.fragment_set_new_password, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static VI3TfJlk eszJ2B0a(View view) {
        int i10 = p261ig.VI3TfJlk.btnSave;
        AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatTextView != null) {
            i10 = p261ig.VI3TfJlk.checkboxLogOutAllDevices;
            CheckBox checkBox = (CheckBox) AAnYcst.eszJ2B0a(view, i10);
            if (checkBox != null) {
                i10 = p261ig.VI3TfJlk.etNewPwd;
                AppCompatEditText appCompatEditText = (AppCompatEditText) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatEditText != null) {
                    i10 = p261ig.VI3TfJlk.etReNewPwd;
                    AppCompatEditText appCompatEditText2 = (AppCompatEditText) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatEditText2 != null) {
                        i10 = p261ig.VI3TfJlk.layoutPwdStrength;
                        PasswordStrengthLayout passwordStrengthLayout = (PasswordStrengthLayout) AAnYcst.eszJ2B0a(view, i10);
                        if (passwordStrengthLayout != null) {
                            i10 = p261ig.VI3TfJlk.lblForAccntLinked;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatTextView2 != null) {
                                i10 = p261ig.VI3TfJlk.lblSetPwd;
                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatTextView3 != null) {
                                    i10 = p261ig.VI3TfJlk.loader;
                                    LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
                                    if (lottieAnimationView != null) {
                                        i10 = p261ig.VI3TfJlk.tilNewPwd;
                                        TextInputLayout textInputLayout = (TextInputLayout) AAnYcst.eszJ2B0a(view, i10);
                                        if (textInputLayout != null) {
                                            i10 = p261ig.VI3TfJlk.tilReNewPwd;
                                            TextInputLayout textInputLayout2 = (TextInputLayout) AAnYcst.eszJ2B0a(view, i10);
                                            if (textInputLayout2 != null) {
                                                return new VI3TfJlk((ScrollView) view, appCompatTextView, checkBox, appCompatEditText, appCompatEditText2, passwordStrengthLayout, appCompatTextView2, appCompatTextView3, lottieAnimationView, textInputLayout, textInputLayout2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.njNibPNp;
    }
}
