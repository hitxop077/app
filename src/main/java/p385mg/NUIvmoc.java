package p385mg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class NUIvmoc implements MY3jR {
    public final AppCompatTextView ca3iT;
    public final AppCompatTextView dNE3s;
    public final ConstraintLayout fdmP9GD;
    public final AppCompatImageView gmzPK;
    public final AppCompatTextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final AppCompatTextView pz7TsV;
    public final AppCompatImageView vo5p9AUA;
    public final AppCompatTextView vskcqLTQ;
    public final AppCompatImageView xINpNt2d;
    public final AppCompatImageView zYD7SXW6;
    public final AppCompatTextView zigsCJW;

    public NUIvmoc(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, ConstraintLayout constraintLayout2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = appCompatImageView;
        this.gmzPK = appCompatImageView2;
        this.zYD7SXW6 = appCompatImageView3;
        this.xINpNt2d = appCompatImageView4;
        this.fdmP9GD = constraintLayout2;
        this.vskcqLTQ = appCompatTextView;
        this.pz7TsV = appCompatTextView2;
        this.dNE3s = appCompatTextView3;
        this.i2VlO = appCompatTextView4;
        this.zigsCJW = appCompatTextView5;
        this.ca3iT = appCompatTextView6;
    }

    public static NUIvmoc eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static NUIvmoc eszJ2B0a(View view) {
        int i10 = VI3TfJlk.imgAlphabet;
        AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatImageView != null) {
            i10 = VI3TfJlk.imgCharacters;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatImageView2 != null) {
                i10 = VI3TfJlk.imgNumeric;
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatImageView3 != null) {
                    i10 = VI3TfJlk.imgSplCharacters;
                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatImageView4 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i10 = VI3TfJlk.lblAlphabet;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatTextView != null) {
                            i10 = VI3TfJlk.lblCharacters;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatTextView2 != null) {
                                i10 = VI3TfJlk.lblNumeric;
                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatTextView3 != null) {
                                    i10 = VI3TfJlk.lblPwdStrength;
                                    AppCompatTextView appCompatTextView4 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                    if (appCompatTextView4 != null) {
                                        i10 = VI3TfJlk.lblSplCharacters;
                                        AppCompatTextView appCompatTextView5 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                        if (appCompatTextView5 != null) {
                                            i10 = VI3TfJlk.txtPwdStrength;
                                            AppCompatTextView appCompatTextView6 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                            if (appCompatTextView6 != null) {
                                                return new NUIvmoc(constraintLayout, appCompatImageView, appCompatImageView2, appCompatImageView3, appCompatImageView4, constraintLayout, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4, appCompatTextView5, appCompatTextView6);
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

    public static NUIvmoc zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Gyx10a.layout_password_strength, viewGroup, false);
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
