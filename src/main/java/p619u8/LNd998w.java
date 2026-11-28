package p619u8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.paytmbank.oauth.view.ProgressViewButton;
import p498q8.GU39Hcg;
import p498q8.W7Cnq5;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w implements MY3jR {
    public final AppCompatImageView dNE3s;
    public final AppCompatTextView fdmP9GD;
    public final ProgressViewButton gmzPK;
    public final Guideline i2VlO;
    public final ConstraintLayout njNibPNp;
    public final AppCompatImageView pz7TsV;
    public final Guideline vo5p9AUA;
    public final Guideline vskcqLTQ;
    public final AppCompatTextView xINpNt2d;
    public final ProgressViewButton zYD7SXW6;
    public final Guideline zigsCJW;

    public LNd998w(ConstraintLayout constraintLayout, Guideline guideline, ProgressViewButton progressViewButton, ProgressViewButton progressViewButton2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, Guideline guideline2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, Guideline guideline3, Guideline guideline4) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = guideline;
        this.gmzPK = progressViewButton;
        this.zYD7SXW6 = progressViewButton2;
        this.xINpNt2d = appCompatTextView;
        this.fdmP9GD = appCompatTextView2;
        this.vskcqLTQ = guideline2;
        this.pz7TsV = appCompatImageView;
        this.dNE3s = appCompatImageView2;
        this.i2VlO = guideline3;
        this.zigsCJW = guideline4;
    }

    public static LNd998w eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(GU39Hcg.fragment_device_binding_error, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static LNd998w eszJ2B0a(View view) {
        int i10 = W7Cnq5.bottomGuide;
        Guideline guideline = (Guideline) AAnYcst.eszJ2B0a(view, i10);
        if (guideline != null) {
            i10 = W7Cnq5.btnOk;
            ProgressViewButton progressViewButton = (ProgressViewButton) AAnYcst.eszJ2B0a(view, i10);
            if (progressViewButton != null) {
                i10 = W7Cnq5.btnProceedAnyway;
                ProgressViewButton progressViewButton2 = (ProgressViewButton) AAnYcst.eszJ2B0a(view, i10);
                if (progressViewButton2 != null) {
                    i10 = W7Cnq5.debErrorDescription;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatTextView != null) {
                        i10 = W7Cnq5.debErrorHeading;
                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatTextView2 != null) {
                            i10 = W7Cnq5.endGuide;
                            Guideline guideline2 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                            if (guideline2 != null) {
                                i10 = W7Cnq5.imgCross;
                                AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatImageView != null) {
                                    i10 = W7Cnq5.ivErrorType;
                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                                    if (appCompatImageView2 != null) {
                                        i10 = W7Cnq5.startGuide;
                                        Guideline guideline3 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                                        if (guideline3 != null) {
                                            i10 = W7Cnq5.topGuide;
                                            Guideline guideline4 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                                            if (guideline4 != null) {
                                                return new LNd998w((ConstraintLayout) view, guideline, progressViewButton, progressViewButton2, appCompatTextView, appCompatTextView2, guideline2, appCompatImageView, appCompatImageView2, guideline3, guideline4);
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
