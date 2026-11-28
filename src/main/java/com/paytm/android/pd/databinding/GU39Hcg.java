package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg implements qxqs40.MY3jR {
    public final AppCompatImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final AppCompatTextView vo5p9AUA;
    public final AppCompatTextView xINpNt2d;
    public final AppCompatTextView zYD7SXW6;

    public GU39Hcg(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = appCompatTextView;
        this.gmzPK = appCompatImageView;
        this.zYD7SXW6 = appCompatTextView2;
        this.xINpNt2d = appCompatTextView3;
    }

    public static GU39Hcg eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(p760z3.VVpVRy.mt_new_lyt_contact_permission_banner, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static GU39Hcg eszJ2B0a(View view) {
        int i10 = p760z3.Bv3FS.cta_allow;
        AppCompatTextView appCompatTextView = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (appCompatTextView != null) {
            i10 = p760z3.Bv3FS.iv_banner_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (appCompatImageView != null) {
                i10 = p760z3.Bv3FS.tv_subtitle;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (appCompatTextView2 != null) {
                    i10 = p760z3.Bv3FS.tv_title;
                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatTextView3 != null) {
                        return new GU39Hcg((ConstraintLayout) view, appCompatTextView, appCompatImageView, appCompatTextView2, appCompatTextView3);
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
