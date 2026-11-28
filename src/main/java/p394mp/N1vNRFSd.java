package p394mp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import p363lp.XbU7b;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class N1vNRFSd implements MY3jR {
    public final AppCompatTextView ca3iT;
    public final LottieAnimationView dNE3s;
    public final AppCompatImageView fdmP9GD;
    public final TextView gmzPK;
    public final Guideline i2VlO;
    public final ConstraintLayout njNibPNp;
    public final AppCompatImageView pz7TsV;
    public final Guideline vo5p9AUA;
    public final AppCompatImageView vskcqLTQ;
    public final AppCompatTextView xINpNt2d;
    public final Guideline zYD7SXW6;
    public final Guideline zigsCJW;

    public N1vNRFSd(ConstraintLayout constraintLayout, Guideline guideline, TextView textView, Guideline guideline2, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, LottieAnimationView lottieAnimationView, Guideline guideline3, Guideline guideline4, AppCompatTextView appCompatTextView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = guideline;
        this.gmzPK = textView;
        this.zYD7SXW6 = guideline2;
        this.xINpNt2d = appCompatTextView;
        this.fdmP9GD = appCompatImageView;
        this.vskcqLTQ = appCompatImageView2;
        this.pz7TsV = appCompatImageView3;
        this.dNE3s = lottieAnimationView;
        this.i2VlO = guideline3;
        this.zigsCJW = guideline4;
        this.ca3iT = appCompatTextView2;
    }

    public static N1vNRFSd eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(XbU7b.fragment_upi_mbl_flow, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static N1vNRFSd eszJ2B0a(View view) {
        int i10 = p363lp.N1vNRFSd.bottomGuide;
        Guideline guideline = (Guideline) AAnYcst.eszJ2B0a(view, i10);
        if (guideline != null) {
            i10 = p363lp.N1vNRFSd.btnFetchAccountTryNow;
            TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                i10 = p363lp.N1vNRFSd.endGuide;
                Guideline guideline2 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                if (guideline2 != null) {
                    i10 = p363lp.N1vNRFSd.fetchAccounts;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatTextView != null) {
                        i10 = p363lp.N1vNRFSd.imgCross;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatImageView != null) {
                            i10 = p363lp.N1vNRFSd.ivMblCreateProfile;
                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatImageView2 != null) {
                                i10 = p363lp.N1vNRFSd.mblLogoUpiPowered;
                                AppCompatImageView appCompatImageView3 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatImageView3 != null) {
                                    i10 = p363lp.N1vNRFSd.mblProgressLoader;
                                    LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
                                    if (lottieAnimationView != null) {
                                        i10 = p363lp.N1vNRFSd.startGuide;
                                        Guideline guideline3 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                                        if (guideline3 != null) {
                                            i10 = p363lp.N1vNRFSd.topGuide;
                                            Guideline guideline4 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                                            if (guideline4 != null) {
                                                i10 = p363lp.N1vNRFSd.tvVerifyDescription;
                                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                                if (appCompatTextView2 != null) {
                                                    return new N1vNRFSd((ConstraintLayout) view, guideline, textView, guideline2, appCompatTextView, appCompatImageView, appCompatImageView2, appCompatImageView3, lottieAnimationView, guideline3, guideline4, appCompatTextView2);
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
