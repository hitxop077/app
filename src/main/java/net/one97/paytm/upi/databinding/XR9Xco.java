package net.one97.paytm.upi.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class XR9Xco implements qxqs40.MY3jR {
    public final ImageView fdmP9GD;
    public final ImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView vo5p9AUA;
    public final ConstraintLayout xINpNt2d;
    public final View zYD7SXW6;

    public XR9Xco(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, View view, ConstraintLayout constraintLayout2, ImageView imageView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = imageView;
        this.zYD7SXW6 = view;
        this.xINpNt2d = constraintLayout2;
        this.fdmP9GD = imageView2;
    }

    public static XR9Xco eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = net.one97.paytm.upi.Bv3FS.caution_text;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = net.one97.paytm.upi.Bv3FS.down_arrow_image_view;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.dummy_view))) != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = net.one97.paytm.upi.Bv3FS.white_image_view;
                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView2 != null) {
                    return new XR9Xco(constraintLayout, textView, imageView, viewEszJ2B0a, constraintLayout, imageView2);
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
