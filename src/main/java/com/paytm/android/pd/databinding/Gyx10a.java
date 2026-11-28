package com.paytm.android.pd.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Gyx10a implements qxqs40.MY3jR {
    public final ConstraintLayout gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ImageView vo5p9AUA;

    public Gyx10a(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = constraintLayout2;
    }

    public static Gyx10a eszJ2B0a(View view) {
        int i10 = p760z3.Bv3FS.img_logo;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        return new Gyx10a(constraintLayout, imageView, constraintLayout);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
