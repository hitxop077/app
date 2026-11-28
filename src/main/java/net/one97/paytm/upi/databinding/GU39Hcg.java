package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class GU39Hcg implements qxqs40.MY3jR {
    public final View bBHqyf;
    public final View ca3iT;
    public final TextView dNE3s;
    public final TextView fdmP9GD;
    public final ImageView gmzPK;
    public final TextView i2VlO;
    public final RelativeLayout njNibPNp;
    public final TextView pz7TsV;
    public final ImageView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final ImageView xINpNt2d;
    public final ImageView zYD7SXW6;
    public final TextView zigsCJW;

    public GU39Hcg(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, View view, View view2) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = imageView2;
        this.zYD7SXW6 = imageView3;
        this.xINpNt2d = imageView4;
        this.fdmP9GD = textView;
        this.vskcqLTQ = textView2;
        this.pz7TsV = textView3;
        this.dNE3s = textView4;
        this.i2VlO = textView5;
        this.zigsCJW = textView6;
        this.ca3iT = view;
        this.bBHqyf = view2;
    }

    public static GU39Hcg eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static GU39Hcg eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        int i10 = net.one97.paytm.upi.Bv3FS.iv_close;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = net.one97.paytm.upi.Bv3FS.iv_qr;
            ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView2 != null) {
                i10 = net.one97.paytm.upi.Bv3FS.tick_1;
                ImageView imageView3 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView3 != null) {
                    i10 = net.one97.paytm.upi.Bv3FS.tick_2;
                    ImageView imageView4 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (imageView4 != null) {
                        i10 = net.one97.paytm.upi.Bv3FS.tv_any_bank;
                        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView != null) {
                            i10 = net.one97.paytm.upi.Bv3FS.tv_header;
                            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView2 != null) {
                                i10 = net.one97.paytm.upi.Bv3FS.tv_no_kyc;
                                TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView3 != null) {
                                    i10 = net.one97.paytm.upi.Bv3FS.tv_paytm_upi;
                                    TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView4 != null) {
                                        i10 = net.one97.paytm.upi.Bv3FS.tv_scan_now;
                                        TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView5 != null) {
                                            i10 = net.one97.paytm.upi.Bv3FS.tv_upi_offer;
                                            TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView6 != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.view))) != null && (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.view_1))) != null) {
                                                return new GU39Hcg((RelativeLayout) view, imageView, imageView2, imageView3, imageView4, textView, textView2, textView3, textView4, textView5, textView6, viewEszJ2B0a, viewEszJ2B0a2);
                                            }
                                        }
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

    public static GU39Hcg zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.activity_upi_home_qreducation, viewGroup, false);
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
