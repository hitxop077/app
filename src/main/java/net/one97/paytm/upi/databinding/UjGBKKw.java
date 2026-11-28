package net.one97.paytm.upi.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class UjGBKKw implements qxqs40.MY3jR {
    public final TextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final UpiCircularImageView vo5p9AUA;

    public UjGBKKw(ConstraintLayout constraintLayout, UpiCircularImageView upiCircularImageView, TextView textView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = upiCircularImageView;
        this.gmzPK = textView;
    }

    public static UjGBKKw eszJ2B0a(View view) {
        int i10 = net.one97.paytm.upi.Bv3FS.imageView;
        UpiCircularImageView upiCircularImageView = (UpiCircularImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (upiCircularImageView != null) {
            i10 = net.one97.paytm.upi.Bv3FS.initialsTextView;
            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                return new UjGBKKw((ConstraintLayout) view, upiCircularImageView, textView);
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
