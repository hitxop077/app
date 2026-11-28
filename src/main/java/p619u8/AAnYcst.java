package p619u8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.oauth.view.LoginInputEditText;
import p498q8.GU39Hcg;
import p498q8.W7Cnq5;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst implements MY3jR {
    public final TextView bBHqyf;
    public final TextView ca3iT;
    public final Bv3FS dNE3s;
    public final LinearLayout fdmP9GD;
    public final LoginInputEditText gmzPK;
    public final TextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final LottieAnimationView pz7TsV;
    public final LoginInputEditText vo5p9AUA;
    public final LinearLayout vskcqLTQ;
    public final ConstraintLayout xINpNt2d;
    public final TextView xnFvJEz;
    public final ConstraintLayout zYD7SXW6;
    public final TextView zigsCJW;

    public AAnYcst(ConstraintLayout constraintLayout, LoginInputEditText loginInputEditText, LoginInputEditText loginInputEditText2, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, LinearLayout linearLayout, LinearLayout linearLayout2, LottieAnimationView lottieAnimationView, Bv3FS bv3FS, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = loginInputEditText;
        this.gmzPK = loginInputEditText2;
        this.zYD7SXW6 = constraintLayout2;
        this.xINpNt2d = constraintLayout3;
        this.fdmP9GD = linearLayout;
        this.vskcqLTQ = linearLayout2;
        this.pz7TsV = lottieAnimationView;
        this.dNE3s = bv3FS;
        this.i2VlO = textView;
        this.zigsCJW = textView2;
        this.ca3iT = textView3;
        this.bBHqyf = textView4;
        this.xnFvJEz = textView5;
    }

    public static AAnYcst eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static AAnYcst eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = W7Cnq5.etLoginPassword;
        LoginInputEditText loginInputEditText = (LoginInputEditText) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (loginInputEditText != null) {
            i10 = W7Cnq5.etLoginUserName;
            LoginInputEditText loginInputEditText2 = (LoginInputEditText) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (loginInputEditText2 != null) {
                i10 = W7Cnq5.layoutButtonLogin;
                ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (constraintLayout != null) {
                    i10 = W7Cnq5.llCreateUser;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (constraintLayout2 != null) {
                        i10 = W7Cnq5.llLoginPassword;
                        LinearLayout linearLayout = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (linearLayout != null) {
                            i10 = W7Cnq5.llLoginUserName;
                            LinearLayout linearLayout2 = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (linearLayout2 != null) {
                                i10 = W7Cnq5.lottieLoader;
                                LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (lottieAnimationView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = W7Cnq5.toolbar))) != null) {
                                    Bv3FS bv3FSEszJ2B0a = Bv3FS.eszJ2B0a(viewEszJ2B0a);
                                    i10 = W7Cnq5.tvCreateUser;
                                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView != null) {
                                        i10 = W7Cnq5.tvError;
                                        TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView2 != null) {
                                            i10 = W7Cnq5.tvForgot;
                                            TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView3 != null) {
                                                i10 = W7Cnq5.tvLoginTitle;
                                                TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (textView4 != null) {
                                                    i10 = W7Cnq5.tvTC;
                                                    TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView5 != null) {
                                                        return new AAnYcst((ConstraintLayout) view, loginInputEditText, loginInputEditText2, constraintLayout, constraintLayout2, linearLayout, linearLayout2, lottieAnimationView, bv3FSEszJ2B0a, textView, textView2, textView3, textView4, textView5);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static AAnYcst zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(GU39Hcg.activity_login, viewGroup, false);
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
