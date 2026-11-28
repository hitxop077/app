package p619u8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import p498q8.GU39Hcg;
import p498q8.W7Cnq5;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd implements MY3jR {
    public final Guideline fdmP9GD;
    public final Guideline gmzPK;
    public final ConstraintLayout njNibPNp;
    public final Guideline vo5p9AUA;
    public final AppCompatTextView vskcqLTQ;
    public final Guideline xINpNt2d;
    public final AppCompatImageView zYD7SXW6;

    public N1vNRFSd(ConstraintLayout constraintLayout, Guideline guideline, Guideline guideline2, AppCompatImageView appCompatImageView, Guideline guideline3, Guideline guideline4, AppCompatTextView appCompatTextView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = guideline;
        this.gmzPK = guideline2;
        this.zYD7SXW6 = appCompatImageView;
        this.xINpNt2d = guideline3;
        this.fdmP9GD = guideline4;
        this.vskcqLTQ = appCompatTextView;
    }

    public static N1vNRFSd eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(GU39Hcg.fragment_device_binding_success, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static N1vNRFSd eszJ2B0a(View view) {
        int i10 = W7Cnq5.bottomGuide;
        Guideline guideline = (Guideline) AAnYcst.eszJ2B0a(view, i10);
        if (guideline != null) {
            i10 = W7Cnq5.endGuide;
            Guideline guideline2 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
            if (guideline2 != null) {
                i10 = W7Cnq5.ivErrorType;
                AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatImageView != null) {
                    i10 = W7Cnq5.startGuide;
                    Guideline guideline3 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                    if (guideline3 != null) {
                        i10 = W7Cnq5.topGuide;
                        Guideline guideline4 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                        if (guideline4 != null) {
                            i10 = W7Cnq5.tv_header;
                            AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatTextView != null) {
                                return new N1vNRFSd((ConstraintLayout) view, guideline, guideline2, appCompatImageView, guideline3, guideline4, appCompatTextView);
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
