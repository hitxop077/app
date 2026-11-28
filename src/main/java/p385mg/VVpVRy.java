package p385mg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.oauth.view.OtpView;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class VVpVRy implements MY3jR {
    public final Guideline bBHqyf;
    public final AppCompatTextView ca3iT;
    public final AppCompatTextView dNE3s;
    public final JmXmcSi fdmP9GD;
    public final AppCompatTextView gmzPK;
    public final LottieAnimationView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final AppCompatTextView pz7TsV;
    public final Barrier vo5p9AUA;
    public final AppCompatTextView vskcqLTQ;
    public final AppCompatImageView xINpNt2d;
    public final AppCompatTextView xnFvJEz;
    public final AppCompatTextView zYD7SXW6;
    public final OtpView zigsCJW;

    public VVpVRy(ConstraintLayout constraintLayout, Barrier barrier, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatImageView appCompatImageView, JmXmcSi jmXmcSi, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, LottieAnimationView lottieAnimationView, OtpView otpView, AppCompatTextView appCompatTextView6, Guideline guideline, AppCompatTextView appCompatTextView7) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = barrier;
        this.gmzPK = appCompatTextView;
        this.zYD7SXW6 = appCompatTextView2;
        this.xINpNt2d = appCompatImageView;
        this.fdmP9GD = jmXmcSi;
        this.vskcqLTQ = appCompatTextView3;
        this.pz7TsV = appCompatTextView4;
        this.dNE3s = appCompatTextView5;
        this.i2VlO = lottieAnimationView;
        this.zigsCJW = otpView;
        this.ca3iT = appCompatTextView6;
        this.bBHqyf = guideline;
        this.xnFvJEz = appCompatTextView7;
    }

    public static VVpVRy eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Gyx10a.fragment_forgot_enter_otp, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static VVpVRy eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = VI3TfJlk.barrier;
        Barrier barrier = (Barrier) AAnYcst.eszJ2B0a(view, i10);
        if (barrier != null) {
            i10 = VI3TfJlk.btnConfirm;
            AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatTextView != null) {
                i10 = VI3TfJlk.error_text_otp;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatTextView2 != null) {
                    i10 = VI3TfJlk.imgOtpError;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatImageView != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = VI3TfJlk.layoutUnableReceiveOtp))) != null) {
                        JmXmcSi jmXmcSiEszJ2B0a = JmXmcSi.eszJ2B0a(viewEszJ2B0a);
                        i10 = VI3TfJlk.lblDesc;
                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatTextView3 != null) {
                            i10 = VI3TfJlk.lblEnterOtp;
                            AppCompatTextView appCompatTextView4 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatTextView4 != null) {
                                i10 = VI3TfJlk.lblOtp;
                                AppCompatTextView appCompatTextView5 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatTextView5 != null) {
                                    i10 = VI3TfJlk.loader;
                                    LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
                                    if (lottieAnimationView != null) {
                                        i10 = VI3TfJlk.otpContainer;
                                        OtpView otpView = (OtpView) AAnYcst.eszJ2B0a(view, i10);
                                        if (otpView != null) {
                                            i10 = VI3TfJlk.requestOtp;
                                            AppCompatTextView appCompatTextView6 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                            if (appCompatTextView6 != null) {
                                                i10 = VI3TfJlk.topGuide;
                                                Guideline guideline = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                                                if (guideline != null) {
                                                    i10 = VI3TfJlk.txtTimer;
                                                    AppCompatTextView appCompatTextView7 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                                    if (appCompatTextView7 != null) {
                                                        return new VVpVRy((ConstraintLayout) view, barrier, appCompatTextView, appCompatTextView2, appCompatImageView, jmXmcSiEszJ2B0a, appCompatTextView3, appCompatTextView4, appCompatTextView5, lottieAnimationView, otpView, appCompatTextView6, guideline, appCompatTextView7);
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

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
