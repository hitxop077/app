package p072c8;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class W7Cnq5 implements MY3jR {
    public final View ca3iT;
    public final AppCompatTextView dNE3s;
    public final ConstraintLayout fdmP9GD;
    public final AppCompatImageView gmzPK;
    public final AppCompatTextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final ConstraintLayout vo5p9AUA;
    public final AppCompatTextView vskcqLTQ;
    public final AppCompatImageView xINpNt2d;
    public final AppCompatImageView zYD7SXW6;
    public final AppCompatTextView zigsCJW;

    public W7Cnq5(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, ConstraintLayout constraintLayout3, AppCompatTextView appCompatTextView, TextView textView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, View view) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
        this.gmzPK = appCompatImageView;
        this.zYD7SXW6 = appCompatImageView2;
        this.xINpNt2d = appCompatImageView3;
        this.fdmP9GD = constraintLayout3;
        this.vskcqLTQ = appCompatTextView;
        this.pz7TsV = textView;
        this.dNE3s = appCompatTextView2;
        this.i2VlO = appCompatTextView3;
        this.zigsCJW = appCompatTextView4;
        this.ca3iT = view;
    }

    public static W7Cnq5 aXYSYCVY(View view) {
        View viewEszJ2B0a;
        int i10 = QLaNltKD.clPermissionDialog;
        ConstraintLayout constraintLayout = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
        if (constraintLayout != null) {
            i10 = QLaNltKD.ivBlurTop;
            AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatImageView != null) {
                i10 = QLaNltKD.iv_close;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatImageView2 != null) {
                    i10 = QLaNltKD.ivImage;
                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatImageView3 != null) {
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                        i10 = QLaNltKD.tv_allow;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatTextView != null) {
                            i10 = QLaNltKD.tvContactPermission;
                            TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                            if (textView != null) {
                                i10 = QLaNltKD.tv_policy;
                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatTextView2 != null) {
                                    i10 = QLaNltKD.tv_subtitle_contatc;
                                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                    if (appCompatTextView3 != null) {
                                        i10 = QLaNltKD.tv_title_contact;
                                        AppCompatTextView appCompatTextView4 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                        if (appCompatTextView4 != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = QLaNltKD.underline))) != null) {
                                            return new W7Cnq5(constraintLayout2, constraintLayout, appCompatImageView, appCompatImageView2, appCompatImageView3, constraintLayout2, appCompatTextView, textView, appCompatTextView2, appCompatTextView3, appCompatTextView4, viewEszJ2B0a);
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
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
