package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.design.v3.components.PaytmButtonV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class H8UuVVi implements qxqs40.MY3jR {
    public final ImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final PaytmButtonV3 vo5p9AUA;
    public final TextView xINpNt2d;
    public final TextView zYD7SXW6;

    public H8UuVVi(ConstraintLayout constraintLayout, PaytmButtonV3 paytmButtonV3, ImageView imageView, TextView textView, TextView textView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = paytmButtonV3;
        this.gmzPK = imageView;
        this.zYD7SXW6 = textView;
        this.xINpNt2d = textView2;
    }

    public static H8UuVVi eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static H8UuVVi eszJ2B0a(View view) {
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.btGotIt;
        PaytmButtonV3 paytmButtonV3 = (PaytmButtonV3) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (paytmButtonV3 != null) {
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.ivClose;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvHeader;
                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvSubHeader;
                    TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView2 != null) {
                        return new H8UuVVi((ConstraintLayout) view, paytmButtonV3, imageView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static H8UuVVi zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.unblocked_user_info_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
