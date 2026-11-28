package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class HicDZW implements qxqs40.MY3jR {
    public final ViewStub fdmP9GD;
    public final QLaNltKD gmzPK;
    public final RelativeLayout njNibPNp;
    public final Toolbar pz7TsV;
    public final ImageView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final ImageView xINpNt2d;
    public final RelativeLayout zYD7SXW6;

    public HicDZW(RelativeLayout relativeLayout, ImageView imageView, QLaNltKD qLaNltKD, RelativeLayout relativeLayout2, ImageView imageView2, ViewStub viewStub, TextView textView, Toolbar toolbar) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = qLaNltKD;
        this.zYD7SXW6 = relativeLayout2;
        this.xINpNt2d = imageView2;
        this.fdmP9GD = viewStub;
        this.vskcqLTQ = textView;
        this.pz7TsV = toolbar;
    }

    public static HicDZW eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static HicDZW eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = net.one97.paytm.upi.Bv3FS.backIv;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.initialContainer))) != null) {
            QLaNltKD qLaNltKDEszJ2B0a = QLaNltKD.eszJ2B0a(viewEszJ2B0a);
            RelativeLayout relativeLayout = (RelativeLayout) view;
            i10 = net.one97.paytm.upi.Bv3FS.shareIv;
            ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView2 != null) {
                i10 = net.one97.paytm.upi.Bv3FS.shareLayout;
                ViewStub viewStub = (ViewStub) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (viewStub != null) {
                    i10 = net.one97.paytm.upi.Bv3FS.titleTv;
                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null) {
                        i10 = net.one97.paytm.upi.Bv3FS.toolbar;
                        Toolbar toolbar = (Toolbar) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (toolbar != null) {
                            return new HicDZW(relativeLayout, imageView, qLaNltKDEszJ2B0a, relativeLayout, imageView2, viewStub, textView, toolbar);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static HicDZW zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.activity_upi_qr_code, viewGroup, false);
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
