package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.progressindicator.CircularProgressIndicator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Jg4Z0Io9 implements qxqs40.MY3jR {
    public final TextView dNE3s;
    public final TextView fdmP9GD;
    public final ImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final ImageView vo5p9AUA;
    public final CircularProgressIndicator vskcqLTQ;
    public final ImageView xINpNt2d;
    public final TextView zYD7SXW6;

    public Jg4Z0Io9(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, ImageView imageView3, TextView textView2, CircularProgressIndicator circularProgressIndicator, TextView textView3, TextView textView4) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = imageView2;
        this.zYD7SXW6 = textView;
        this.xINpNt2d = imageView3;
        this.fdmP9GD = textView2;
        this.vskcqLTQ = circularProgressIndicator;
        this.pz7TsV = textView3;
        this.dNE3s = textView4;
    }

    public static Jg4Z0Io9 eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.bottomsheet_aotp_common, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Jg4Z0Io9 eszJ2B0a(View view) {
        int i10 = net.one97.paytm.upi.Bv3FS.closeIcon;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = net.one97.paytm.upi.Bv3FS.errorIndicator;
            ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView2 != null) {
                i10 = net.one97.paytm.upi.Bv3FS.heading;
                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    i10 = net.one97.paytm.upi.Bv3FS.image;
                    ImageView imageView3 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (imageView3 != null) {
                        i10 = net.one97.paytm.upi.Bv3FS.primaryButton;
                        TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            i10 = net.one97.paytm.upi.Bv3FS.progress;
                            CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (circularProgressIndicator != null) {
                                i10 = net.one97.paytm.upi.Bv3FS.secondaryButton;
                                TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView3 != null) {
                                    i10 = net.one97.paytm.upi.Bv3FS.subHeading;
                                    TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView4 != null) {
                                        return new Jg4Z0Io9((ConstraintLayout) view, imageView, imageView2, textView, imageView3, textView2, circularProgressIndicator, textView3, textView4);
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

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
