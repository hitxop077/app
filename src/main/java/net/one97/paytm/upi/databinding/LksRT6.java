package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.one97.paytm.design.v3.components.PaytmButtonV3;
import net.one97.paytm.design.v3.components.PaytmCheckBoxV3;
import net.one97.paytm.upi.transaction.common.SmoothTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class LksRT6 implements qxqs40.MY3jR {
    public final SmoothTextView dNE3s;
    public final TextView fdmP9GD;
    public final PaytmCheckBoxV3 gmzPK;
    public final RelativeLayout njNibPNp;
    public final TextView pz7TsV;
    public final View vo5p9AUA;
    public final PaytmButtonV3 vskcqLTQ;
    public final ImageView xINpNt2d;
    public final ImageView zYD7SXW6;

    public LksRT6(RelativeLayout relativeLayout, View view, PaytmCheckBoxV3 paytmCheckBoxV3, ImageView imageView, ImageView imageView2, TextView textView, PaytmButtonV3 paytmButtonV3, TextView textView2, SmoothTextView smoothTextView) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = view;
        this.gmzPK = paytmCheckBoxV3;
        this.zYD7SXW6 = imageView;
        this.xINpNt2d = imageView2;
        this.fdmP9GD = textView;
        this.vskcqLTQ = paytmButtonV3;
        this.pz7TsV = textView2;
        this.dNE3s = smoothTextView;
    }

    public static LksRT6 eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static LksRT6 eszJ2B0a(View view) {
        int i10 = net.one97.paytm.upi.Bv3FS.blue_bg_view;
        View viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a != null) {
            i10 = net.one97.paytm.upi.Bv3FS.checkbox;
            PaytmCheckBoxV3 paytmCheckBoxV3 = (PaytmCheckBoxV3) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (paytmCheckBoxV3 != null) {
                i10 = net.one97.paytm.upi.Bv3FS.ivCross;
                ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView != null) {
                    i10 = net.one97.paytm.upi.Bv3FS.ivIcon;
                    ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (imageView2 != null) {
                        i10 = net.one97.paytm.upi.Bv3FS.tv_desc;
                        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView != null) {
                            i10 = net.one97.paytm.upi.Bv3FS.tv_got_it;
                            PaytmButtonV3 paytmButtonV3 = (PaytmButtonV3) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (paytmButtonV3 != null) {
                                i10 = net.one97.paytm.upi.Bv3FS.tv_header;
                                TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView2 != null) {
                                    i10 = net.one97.paytm.upi.Bv3FS.tv_heading;
                                    SmoothTextView smoothTextView = (SmoothTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (smoothTextView != null) {
                                        return new LksRT6((RelativeLayout) view, viewEszJ2B0a, paytmCheckBoxV3, imageView, imageView2, textView, paytmButtonV3, textView2, smoothTextView);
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

    public static LksRT6 zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.dialog_upi_security, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.njNibPNp;
    }
}
