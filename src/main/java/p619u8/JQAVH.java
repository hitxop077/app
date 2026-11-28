package p619u8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.paytmbank.oauth.view.CircleProgressBar;
import p498q8.GU39Hcg;
import p498q8.W7Cnq5;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JQAVH implements MY3jR {
    public final AppCompatTextView dNE3s;
    public final AppCompatImageView fdmP9GD;
    public final CircleProgressBar gmzPK;
    public final AppCompatTextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final Guideline pz7TsV;
    public final Guideline vo5p9AUA;
    public final Guideline vskcqLTQ;
    public final AppCompatImageView xINpNt2d;
    public final Guideline zYD7SXW6;
    public final AppCompatTextView zigsCJW;

    public JQAVH(ConstraintLayout constraintLayout, Guideline guideline, CircleProgressBar circleProgressBar, Guideline guideline2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, Guideline guideline3, Guideline guideline4, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = guideline;
        this.gmzPK = circleProgressBar;
        this.zYD7SXW6 = guideline2;
        this.xINpNt2d = appCompatImageView;
        this.fdmP9GD = appCompatImageView2;
        this.vskcqLTQ = guideline3;
        this.pz7TsV = guideline4;
        this.dNE3s = appCompatTextView;
        this.i2VlO = appCompatTextView2;
        this.zigsCJW = appCompatTextView3;
    }

    public static JQAVH eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(GU39Hcg.fragment_verifying_mobile_number, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static JQAVH eszJ2B0a(View view) {
        int i10 = W7Cnq5.bottomGuide;
        Guideline guideline = (Guideline) AAnYcst.eszJ2B0a(view, i10);
        if (guideline != null) {
            i10 = W7Cnq5.circleProgressBar;
            CircleProgressBar circleProgressBar = (CircleProgressBar) AAnYcst.eszJ2B0a(view, i10);
            if (circleProgressBar != null) {
                i10 = W7Cnq5.endGuide;
                Guideline guideline2 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                if (guideline2 != null) {
                    i10 = W7Cnq5.imgCross;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatImageView != null) {
                        i10 = W7Cnq5.imgPhone;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatImageView2 != null) {
                            i10 = W7Cnq5.startGuide;
                            Guideline guideline3 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                            if (guideline3 != null) {
                                i10 = W7Cnq5.topGuide;
                                Guideline guideline4 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                                if (guideline4 != null) {
                                    i10 = W7Cnq5.tv_description;
                                    AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                    if (appCompatTextView != null) {
                                        i10 = W7Cnq5.tvHeader;
                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                        if (appCompatTextView2 != null) {
                                            i10 = W7Cnq5.tvTimer;
                                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                            if (appCompatTextView3 != null) {
                                                return new JQAVH((ConstraintLayout) view, guideline, circleProgressBar, guideline2, appCompatImageView, appCompatImageView2, guideline3, guideline4, appCompatTextView, appCompatTextView2, appCompatTextView3);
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
