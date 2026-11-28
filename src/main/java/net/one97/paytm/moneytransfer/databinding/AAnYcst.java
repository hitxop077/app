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
public final class AAnYcst implements qxqs40.MY3jR {
    public final TextView fdmP9GD;
    public final ImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final PaytmButtonV3 vo5p9AUA;
    public final TextView vskcqLTQ;
    public final TextView xINpNt2d;
    public final TextView zYD7SXW6;

    public AAnYcst(ConstraintLayout constraintLayout, PaytmButtonV3 paytmButtonV3, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = paytmButtonV3;
        this.gmzPK = imageView;
        this.zYD7SXW6 = textView;
        this.xINpNt2d = textView2;
        this.fdmP9GD = textView3;
        this.vskcqLTQ = textView4;
        this.pz7TsV = textView5;
    }

    public static AAnYcst eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static AAnYcst eszJ2B0a(View view) {
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.btGotIt;
        PaytmButtonV3 paytmButtonV3 = (PaytmButtonV3) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (paytmButtonV3 != null) {
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.ivClose;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvBlockUserDeepLink;
                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvHeader;
                    TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView2 != null) {
                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvSubHeader;
                        TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView3 != null) {
                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvSubheader_point_one;
                            TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView4 != null) {
                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvSubheader_point_two;
                                TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView5 != null) {
                                    return new AAnYcst((ConstraintLayout) view, paytmButtonV3, imageView, textView, textView2, textView3, textView4, textView5);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static AAnYcst zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.blocked_user_info_fragment, viewGroup, false);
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
