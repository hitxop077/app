package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Placeholder;
import com.paytm.android.pd.tomobile.widgets.CircularImageView;
import com.paytm.android.pd.tomobile.widgets.CircularTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Lx1jI implements qxqs40.MY3jR {
    public final AppCompatImageView bBHqyf;
    public final AppCompatImageView cOkM2;
    public final ImageView ca3iT;
    public final TextView dNE3s;
    public final View fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final AppCompatTextView i2VlO;
    public final View lw3QOa;
    public final ConstraintLayout njNibPNp;
    public final CircularTextView pz7TsV;
    public final TextView qLTwSRg;
    public final TextView sRtu3PUY;
    public final View vo5p9AUA;
    public final CircularImageView vskcqLTQ;
    public final Barrier xINpNt2d;
    public final AppCompatImageView xnFvJEz;
    public final Placeholder ytgMq;
    public final View zYD7SXW6;
    public final AppCompatTextView zigsCJW;

    public Lx1jI(ConstraintLayout constraintLayout, View view, ConstraintLayout constraintLayout2, View view2, Barrier barrier, View view3, CircularImageView circularImageView, CircularTextView circularTextView, TextView textView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, ImageView imageView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, TextView textView2, Placeholder placeholder, View view4, TextView textView3) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = view;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = view2;
        this.xINpNt2d = barrier;
        this.fdmP9GD = view3;
        this.vskcqLTQ = circularImageView;
        this.pz7TsV = circularTextView;
        this.dNE3s = textView;
        this.i2VlO = appCompatTextView;
        this.zigsCJW = appCompatTextView2;
        this.ca3iT = imageView;
        this.bBHqyf = appCompatImageView;
        this.xnFvJEz = appCompatImageView2;
        this.cOkM2 = appCompatImageView3;
        this.sRtu3PUY = textView2;
        this.ytgMq = placeholder;
        this.lw3QOa = view4;
        this.qLTwSRg = textView3;
    }

    public static Lx1jI eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(p760z3.VVpVRy.mt_new_mapper_layout_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Lx1jI eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        int i10 = p760z3.Bv3FS.avatarColumn;
        View viewEszJ2B0a3 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a3 != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = p760z3.Bv3FS.ctaAnchor;
            View viewEszJ2B0a4 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (viewEszJ2B0a4 != null) {
                i10 = p760z3.Bv3FS.ctaBarrier;
                Barrier barrier = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (barrier != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = p760z3.Bv3FS.item_divider))) != null) {
                    i10 = p760z3.Bv3FS.item_image;
                    CircularImageView circularImageView = (CircularImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (circularImageView != null) {
                        i10 = p760z3.Bv3FS.item_initials;
                        CircularTextView circularTextView = (CircularTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (circularTextView != null) {
                            i10 = p760z3.Bv3FS.item_meta;
                            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView != null) {
                                i10 = p760z3.Bv3FS.item_subtitle;
                                AppCompatTextView appCompatTextView = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatTextView != null) {
                                    i10 = p760z3.Bv3FS.item_title;
                                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (appCompatTextView2 != null) {
                                        i10 = p760z3.Bv3FS.iv_chevron;
                                        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (imageView != null) {
                                            i10 = p760z3.Bv3FS.iv_instrument;
                                            AppCompatImageView appCompatImageView = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (appCompatImageView != null) {
                                                i10 = p760z3.Bv3FS.iv_status_icon;
                                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (appCompatImageView2 != null) {
                                                    i10 = p760z3.Bv3FS.iv_verified_tick;
                                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (appCompatImageView3 != null) {
                                                        i10 = p760z3.Bv3FS.payCta;
                                                        TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (textView2 != null) {
                                                            i10 = p760z3.Bv3FS.profile;
                                                            Placeholder placeholder = (Placeholder) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (placeholder != null && (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = p760z3.Bv3FS.textBottomAnchor))) != null) {
                                                                i10 = p760z3.Bv3FS.txtBusinessProfile;
                                                                TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                if (textView3 != null) {
                                                                    return new Lx1jI(constraintLayout, viewEszJ2B0a3, constraintLayout, viewEszJ2B0a4, barrier, viewEszJ2B0a, circularImageView, circularTextView, textView, appCompatTextView, appCompatTextView2, imageView, appCompatImageView, appCompatImageView2, appCompatImageView3, textView2, placeholder, viewEszJ2B0a2, textView3);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
