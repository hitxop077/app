package net.one97.paytm.moneytransfer.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class HicDZW implements qxqs40.MY3jR {
    public final ConstraintLayout njNibPNp;
    public final ImageView vo5p9AUA;

    public HicDZW(ConstraintLayout constraintLayout, ImageView imageView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
    }

    public static HicDZW eszJ2B0a(View view) {
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.imgLogo;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            return new HicDZW((ConstraintLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
