package p619u8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import p498q8.GU39Hcg;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class W7Cnq5 implements MY3jR {
    public final AppCompatTextView bBHqyf;
    public final AppCompatTextView cOkM2;
    public final Guideline ca3iT;
    public final AppCompatImageView dNE3s;
    public final AppCompatImageView fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final AppCompatImageView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final AppCompatImageView pz7TsV;
    public final Guideline vo5p9AUA;
    public final AppCompatImageView vskcqLTQ;
    public final Guideline xINpNt2d;
    public final AppCompatTextView xnFvJEz;
    public final ConstraintLayout zYD7SXW6;
    public final Guideline zigsCJW;

    public W7Cnq5(ConstraintLayout constraintLayout, Guideline guideline, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, Guideline guideline2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, AppCompatImageView appCompatImageView5, Guideline guideline3, Guideline guideline4, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = guideline;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = constraintLayout3;
        this.xINpNt2d = guideline2;
        this.fdmP9GD = appCompatImageView;
        this.vskcqLTQ = appCompatImageView2;
        this.pz7TsV = appCompatImageView3;
        this.dNE3s = appCompatImageView4;
        this.i2VlO = appCompatImageView5;
        this.zigsCJW = guideline3;
        this.ca3iT = guideline4;
        this.bBHqyf = appCompatTextView;
        this.xnFvJEz = appCompatTextView2;
        this.cOkM2 = appCompatTextView3;
    }

    public static W7Cnq5 eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(GU39Hcg.fragment_select_sim_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static W7Cnq5 eszJ2B0a(View view) {
        int i10 = p498q8.W7Cnq5.bottomGuide;
        Guideline guideline = (Guideline) AAnYcst.eszJ2B0a(view, i10);
        if (guideline != null) {
            i10 = p498q8.W7Cnq5.carrierSelection1;
            ConstraintLayout constraintLayout = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
            if (constraintLayout != null) {
                i10 = p498q8.W7Cnq5.carrierSelection2;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
                if (constraintLayout2 != null) {
                    i10 = p498q8.W7Cnq5.endGuide;
                    Guideline guideline2 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                    if (guideline2 != null) {
                        i10 = p498q8.W7Cnq5.imgCross;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatImageView != null) {
                            i10 = p498q8.W7Cnq5.ivSIM1;
                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatImageView2 != null) {
                                i10 = p498q8.W7Cnq5.ivSIM2;
                                AppCompatImageView appCompatImageView3 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatImageView3 != null) {
                                    i10 = p498q8.W7Cnq5.ivSelection1;
                                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                                    if (appCompatImageView4 != null) {
                                        i10 = p498q8.W7Cnq5.ivSelection2;
                                        AppCompatImageView appCompatImageView5 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                                        if (appCompatImageView5 != null) {
                                            i10 = p498q8.W7Cnq5.startGuide;
                                            Guideline guideline3 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                                            if (guideline3 != null) {
                                                i10 = p498q8.W7Cnq5.topGuide;
                                                Guideline guideline4 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                                                if (guideline4 != null) {
                                                    i10 = p498q8.W7Cnq5.tvCarrier1;
                                                    AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                                    if (appCompatTextView != null) {
                                                        i10 = p498q8.W7Cnq5.tvCarrier2;
                                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                                        if (appCompatTextView2 != null) {
                                                            i10 = p498q8.W7Cnq5.tv_header;
                                                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                                            if (appCompatTextView3 != null) {
                                                                return new W7Cnq5((ConstraintLayout) view, guideline, constraintLayout, constraintLayout2, guideline2, appCompatImageView, appCompatImageView2, appCompatImageView3, appCompatImageView4, appCompatImageView5, guideline3, guideline4, appCompatTextView, appCompatTextView2, appCompatTextView3);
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
