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
public final class VI3TfJlk implements qxqs40.MY3jR {
    public final AppCompatImageView bBHqyf;
    public final ImageView cOkM2;
    public final AppCompatImageView ca3iT;
    public final TextView dNE3s;
    public final View fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final AppCompatTextView i2VlO;
    public final View kEFka3;
    public final TextView lw3QOa;
    public final TextView nhkrxQ;
    public final ConstraintLayout njNibPNp;
    public final CircularTextView pz7TsV;
    public final Placeholder qLTwSRg;
    public final AppCompatImageView sRtu3PUY;
    public final View vo5p9AUA;
    public final CircularImageView vskcqLTQ;
    public final View xINpNt2d;
    public final ImageView xnFvJEz;
    public final AppCompatImageView ytgMq;
    public final Barrier zYD7SXW6;
    public final AppCompatTextView zigsCJW;

    public VI3TfJlk(ConstraintLayout constraintLayout, View view, ConstraintLayout constraintLayout2, Barrier barrier, View view2, View view3, CircularImageView circularImageView, CircularTextView circularTextView, TextView textView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ImageView imageView, ImageView imageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, TextView textView2, Placeholder placeholder, View view4, TextView textView3) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = view;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = barrier;
        this.xINpNt2d = view2;
        this.fdmP9GD = view3;
        this.vskcqLTQ = circularImageView;
        this.pz7TsV = circularTextView;
        this.dNE3s = textView;
        this.i2VlO = appCompatTextView;
        this.zigsCJW = appCompatTextView2;
        this.ca3iT = appCompatImageView;
        this.bBHqyf = appCompatImageView2;
        this.xnFvJEz = imageView;
        this.cOkM2 = imageView2;
        this.sRtu3PUY = appCompatImageView3;
        this.ytgMq = appCompatImageView4;
        this.lw3QOa = textView2;
        this.qLTwSRg = placeholder;
        this.kEFka3 = view4;
        this.nhkrxQ = textView3;
    }

    public static VI3TfJlk eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(p760z3.VVpVRy.pd_recent_row, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static VI3TfJlk eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        View viewEszJ2B0a3;
        int i10 = p760z3.Bv3FS.avatarColumn;
        View viewEszJ2B0a4 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a4 != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = p760z3.Bv3FS.ctaBarrier;
            Barrier barrier = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (barrier != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = p760z3.Bv3FS.imgBlurSearch))) != null && (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = p760z3.Bv3FS.item_divider))) != null) {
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
                                    i10 = p760z3.Bv3FS.iv_file_icon;
                                    AppCompatImageView appCompatImageView = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (appCompatImageView != null) {
                                        i10 = p760z3.Bv3FS.iv_instrument;
                                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (appCompatImageView2 != null) {
                                            i10 = p760z3.Bv3FS.ivInwardIcon;
                                            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (imageView != null) {
                                                i10 = p760z3.Bv3FS.ivPinUnPin;
                                                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (imageView2 != null) {
                                                    i10 = p760z3.Bv3FS.iv_status_icon;
                                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (appCompatImageView3 != null) {
                                                        i10 = p760z3.Bv3FS.iv_verified_tick;
                                                        AppCompatImageView appCompatImageView4 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (appCompatImageView4 != null) {
                                                            i10 = p760z3.Bv3FS.payCta;
                                                            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (textView2 != null) {
                                                                i10 = p760z3.Bv3FS.profile;
                                                                Placeholder placeholder = (Placeholder) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                if (placeholder != null && (viewEszJ2B0a3 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = p760z3.Bv3FS.textBottomAnchor))) != null) {
                                                                    i10 = p760z3.Bv3FS.txtBusinessProfile;
                                                                    TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                    if (textView3 != null) {
                                                                        return new VI3TfJlk(constraintLayout, viewEszJ2B0a4, constraintLayout, barrier, viewEszJ2B0a, viewEszJ2B0a2, circularImageView, circularTextView, textView, appCompatTextView, appCompatTextView2, appCompatImageView, appCompatImageView2, imageView, imageView2, appCompatImageView3, appCompatImageView4, textView2, placeholder, viewEszJ2B0a3, textView3);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
