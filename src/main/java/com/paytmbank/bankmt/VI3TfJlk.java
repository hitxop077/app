package com.paytmbank.bankmt;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VI3TfJlk implements qxqs40.MY3jR {
    public final TextView dNE3s;
    public final TextView fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final ImageView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final LinearLayout xINpNt2d;
    public final ConstraintLayout zYD7SXW6;

    public VI3TfJlk(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = constraintLayout3;
        this.xINpNt2d = linearLayout;
        this.fdmP9GD = textView;
        this.vskcqLTQ = textView2;
        this.pz7TsV = textView3;
        this.dNE3s = textView4;
    }

    public static VI3TfJlk aXYSYCVY(View view) {
        int i10 = CWlPQz9u.alertIcon;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = CWlPQz9u.banner;
            ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (constraintLayout != null) {
                ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                i10 = CWlPQz9u.goBackBtn;
                LinearLayout linearLayout = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (linearLayout != null) {
                    i10 = CWlPQz9u.heading;
                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null) {
                        i10 = CWlPQz9u.message;
                        TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            i10 = CWlPQz9u.refreshBtn;
                            TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView3 != null) {
                                i10 = CWlPQz9u.refreshTimerText;
                                TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView4 != null) {
                                    return new VI3TfJlk(constraintLayout2, imageView, constraintLayout, constraintLayout2, linearLayout, textView, textView2, textView3, textView4);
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
