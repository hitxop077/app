package p385mg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputLayout;
import net.one97.paytm.oauth.view.MobilePrefixEditText;
import net.one97.paytm.oauth.view.ProgressViewButton;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Bv3FS implements MY3jR {
    public final TextInputLayout dNE3s;
    public final JmXmcSi fdmP9GD;
    public final AppCompatTextView gmzPK;
    public final AppCompatTextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final AppCompatTextView pz7TsV;
    public final ProgressViewButton vo5p9AUA;
    public final AppCompatTextView vskcqLTQ;
    public final AppCompatImageView xINpNt2d;
    public final MobilePrefixEditText zYD7SXW6;

    public Bv3FS(ConstraintLayout constraintLayout, ProgressViewButton progressViewButton, AppCompatTextView appCompatTextView, MobilePrefixEditText mobilePrefixEditText, AppCompatImageView appCompatImageView, JmXmcSi jmXmcSi, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, TextInputLayout textInputLayout, AppCompatTextView appCompatTextView4) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = progressViewButton;
        this.gmzPK = appCompatTextView;
        this.zYD7SXW6 = mobilePrefixEditText;
        this.xINpNt2d = appCompatImageView;
        this.fdmP9GD = jmXmcSi;
        this.vskcqLTQ = appCompatTextView2;
        this.pz7TsV = appCompatTextView3;
        this.dNE3s = textInputLayout;
        this.i2VlO = appCompatTextView4;
    }

    public static Bv3FS eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Gyx10a.fragment_forgot_enter_number, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Bv3FS eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = VI3TfJlk.btnProceedSecurely;
        ProgressViewButton progressViewButton = (ProgressViewButton) AAnYcst.eszJ2B0a(view, i10);
        if (progressViewButton != null) {
            i10 = VI3TfJlk.error_text_otp;
            AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatTextView != null) {
                i10 = VI3TfJlk.etMobileNo;
                MobilePrefixEditText mobilePrefixEditText = (MobilePrefixEditText) AAnYcst.eszJ2B0a(view, i10);
                if (mobilePrefixEditText != null) {
                    i10 = VI3TfJlk.imgOtpError;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatImageView != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = VI3TfJlk.layoutUnableReceiveOtp))) != null) {
                        JmXmcSi jmXmcSiEszJ2B0a = JmXmcSi.eszJ2B0a(viewEszJ2B0a);
                        i10 = VI3TfJlk.lblEnterNumber;
                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatTextView2 != null) {
                            i10 = VI3TfJlk.lblForgotPwd;
                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatTextView3 != null) {
                                i10 = VI3TfJlk.tilMobileNo;
                                TextInputLayout textInputLayout = (TextInputLayout) AAnYcst.eszJ2B0a(view, i10);
                                if (textInputLayout != null) {
                                    i10 = VI3TfJlk.tvTnC;
                                    AppCompatTextView appCompatTextView4 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                    if (appCompatTextView4 != null) {
                                        return new Bv3FS((ConstraintLayout) view, progressViewButton, appCompatTextView, mobilePrefixEditText, appCompatImageView, jmXmcSiEszJ2B0a, appCompatTextView2, appCompatTextView3, textInputLayout, appCompatTextView4);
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
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
