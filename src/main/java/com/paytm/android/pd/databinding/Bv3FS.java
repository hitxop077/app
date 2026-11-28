package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytm.android.pd.tomobile.widgets.CircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Bv3FS implements qxqs40.MY3jR {
    public final TextView dNE3s;
    public final CircularImageView fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ImageView pz7TsV;
    public final View vo5p9AUA;
    public final AppCompatTextView vskcqLTQ;
    public final Barrier xINpNt2d;
    public final View zYD7SXW6;

    public Bv3FS(ConstraintLayout constraintLayout, View view, ConstraintLayout constraintLayout2, View view2, Barrier barrier, CircularImageView circularImageView, AppCompatTextView appCompatTextView, ImageView imageView, TextView textView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = view;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = view2;
        this.xINpNt2d = barrier;
        this.fdmP9GD = circularImageView;
        this.vskcqLTQ = appCompatTextView;
        this.pz7TsV = imageView;
        this.dNE3s = textView;
    }

    public static Bv3FS eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(p760z3.VVpVRy.mt_new_mapper_proceed_layout_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Bv3FS eszJ2B0a(View view) {
        int i10 = p760z3.Bv3FS.avatarColumn;
        View viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = p760z3.Bv3FS.ctaAnchor;
            View viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (viewEszJ2B0a2 != null) {
                i10 = p760z3.Bv3FS.ctaBarrier;
                Barrier barrier = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (barrier != null) {
                    i10 = p760z3.Bv3FS.item_image;
                    CircularImageView circularImageView = (CircularImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (circularImageView != null) {
                        i10 = p760z3.Bv3FS.item_title;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatTextView != null) {
                            i10 = p760z3.Bv3FS.iv_chevron;
                            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (imageView != null) {
                                i10 = p760z3.Bv3FS.payCta;
                                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView != null) {
                                    return new Bv3FS(constraintLayout, viewEszJ2B0a, constraintLayout, viewEszJ2B0a2, barrier, circularImageView, appCompatTextView, imageView, textView);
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
