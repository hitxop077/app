package p072c8;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd implements MY3jR {
    public final View dNE3s;
    public final AppCompatTextView fdmP9GD;
    public final AppCompatImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final AppCompatTextView pz7TsV;
    public final AppCompatTextView vo5p9AUA;
    public final AppCompatTextView vskcqLTQ;
    public final ImageView xINpNt2d;
    public final ImageView zYD7SXW6;

    public N1vNRFSd(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView, ImageView imageView, ImageView imageView2, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, View view) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = appCompatTextView;
        this.gmzPK = appCompatImageView;
        this.zYD7SXW6 = imageView;
        this.xINpNt2d = imageView2;
        this.fdmP9GD = appCompatTextView2;
        this.vskcqLTQ = appCompatTextView3;
        this.pz7TsV = appCompatTextView4;
        this.dNE3s = view;
    }

    public static N1vNRFSd aXYSYCVY(View view) {
        View viewEszJ2B0a;
        int i10 = QLaNltKD.cta_allow;
        AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatTextView != null) {
            i10 = QLaNltKD.iv_banner;
            AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatImageView != null) {
                i10 = QLaNltKD.iv_sample;
                ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                if (imageView != null) {
                    i10 = QLaNltKD.iv_sample1;
                    ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (imageView2 != null) {
                        i10 = QLaNltKD.tv_privacy;
                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatTextView2 != null) {
                            i10 = QLaNltKD.tv_subtitle;
                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatTextView3 != null) {
                                i10 = QLaNltKD.tv_title;
                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatTextView4 != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = QLaNltKD.underline))) != null) {
                                    return new N1vNRFSd((ConstraintLayout) view, appCompatTextView, appCompatImageView, imageView, imageView2, appCompatTextView2, appCompatTextView3, appCompatTextView4, viewEszJ2B0a);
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
