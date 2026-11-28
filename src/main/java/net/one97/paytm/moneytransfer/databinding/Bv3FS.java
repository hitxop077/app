package net.one97.paytm.moneytransfer.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.design.element.PaytmButton;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Bv3FS implements qxqs40.MY3jR {
    public final TextView dNE3s;
    public final TextView fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final ImageView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final PaytmButton xINpNt2d;
    public final ConstraintLayout zYD7SXW6;

    public Bv3FS(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, PaytmButton paytmButton, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = constraintLayout3;
        this.xINpNt2d = paytmButton;
        this.fdmP9GD = textView;
        this.vskcqLTQ = textView2;
        this.pz7TsV = textView3;
        this.dNE3s = textView4;
    }

    public static Bv3FS eszJ2B0a(View view) {
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.alertIcon;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.banner;
            ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (constraintLayout != null) {
                ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.goBackBtn;
                PaytmButton paytmButton = (PaytmButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (paytmButton != null) {
                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.heading;
                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null) {
                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.message;
                        TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.refreshBtn;
                            TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView3 != null) {
                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.refreshTimerText;
                                TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView4 != null) {
                                    return new Bv3FS(constraintLayout2, imageView, constraintLayout, constraintLayout2, paytmButton, textView, textView2, textView3, textView4);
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
