package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Placeholder;
import com.paytm.android.pd.tomobile.widgets.CircularImageView;
import com.paytm.android.pd.tomobile.widgets.CircularTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class U080F implements qxqs40.MY3jR {
    public final AppCompatTextView dNE3s;
    public final CircularImageView fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final TextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final AppCompatTextView pz7TsV;
    public final View vo5p9AUA;
    public final CircularTextView vskcqLTQ;
    public final View xINpNt2d;
    public final Barrier zYD7SXW6;
    public final Placeholder zigsCJW;

    public U080F(ConstraintLayout constraintLayout, View view, ConstraintLayout constraintLayout2, Barrier barrier, View view2, CircularImageView circularImageView, CircularTextView circularTextView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, TextView textView, Placeholder placeholder) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = view;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = barrier;
        this.xINpNt2d = view2;
        this.fdmP9GD = circularImageView;
        this.vskcqLTQ = circularTextView;
        this.pz7TsV = appCompatTextView;
        this.dNE3s = appCompatTextView2;
        this.i2VlO = textView;
        this.zigsCJW = placeholder;
    }

    public static U080F eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(p760z3.VVpVRy.pd_contact_row, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static U080F eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = p760z3.Bv3FS.avatarColumn;
        View viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a2 != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = p760z3.Bv3FS.ctaBarrier;
            Barrier barrier = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (barrier != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = p760z3.Bv3FS.item_divider))) != null) {
                i10 = p760z3.Bv3FS.item_image;
                CircularImageView circularImageView = (CircularImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (circularImageView != null) {
                    i10 = p760z3.Bv3FS.item_initials;
                    CircularTextView circularTextView = (CircularTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (circularTextView != null) {
                        i10 = p760z3.Bv3FS.item_subtitle;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatTextView != null) {
                            i10 = p760z3.Bv3FS.item_title;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatTextView2 != null) {
                                i10 = p760z3.Bv3FS.payCta;
                                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView != null) {
                                    i10 = p760z3.Bv3FS.profile;
                                    Placeholder placeholder = (Placeholder) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (placeholder != null) {
                                        return new U080F(constraintLayout, viewEszJ2B0a2, constraintLayout, barrier, viewEszJ2B0a, circularImageView, circularTextView, appCompatTextView, appCompatTextView2, textView, placeholder);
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
