package com.paytmbank.bankmt;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LksRT6 implements qxqs40.MY3jR {
    public final Button fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ImageView vo5p9AUA;
    public final TextView xINpNt2d;
    public final ConstraintLayout zYD7SXW6;

    public LksRT6(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, Button button) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = constraintLayout3;
        this.xINpNt2d = textView;
        this.fdmP9GD = button;
    }

    public static LksRT6 aXYSYCVY(View view) {
        int i10 = CWlPQz9u.alertIcon;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = CWlPQz9u.banner;
            ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (constraintLayout != null) {
                ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                i10 = CWlPQz9u.info_text;
                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    i10 = CWlPQz9u.retry;
                    Button button = (Button) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (button != null) {
                        return new LksRT6(constraintLayout2, imageView, constraintLayout, constraintLayout2, textView, button);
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
