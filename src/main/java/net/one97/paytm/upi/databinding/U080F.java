package net.one97.paytm.upi.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class U080F implements qxqs40.MY3jR {
    public final TextView ca3iT;
    public final TextView dNE3s;
    public final UpiCircularImageView fdmP9GD;
    public final View gmzPK;
    public final TextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final TextView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final TextView xINpNt2d;
    public final ImageView zYD7SXW6;
    public final TextView zigsCJW;

    public U080F(ConstraintLayout constraintLayout, TextView textView, View view, ImageView imageView, TextView textView2, UpiCircularImageView upiCircularImageView, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = view;
        this.zYD7SXW6 = imageView;
        this.xINpNt2d = textView2;
        this.fdmP9GD = upiCircularImageView;
        this.vskcqLTQ = textView3;
        this.pz7TsV = textView4;
        this.dNE3s = textView5;
        this.i2VlO = textView6;
        this.zigsCJW = textView7;
        this.ca3iT = textView8;
    }

    public static U080F eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = net.one97.paytm.upi.Bv3FS.amountTextView;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.background))) != null) {
            i10 = net.one97.paytm.upi.Bv3FS.crossImage;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = net.one97.paytm.upi.Bv3FS.declinePlaceholder;
                TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView2 != null) {
                    i10 = net.one97.paytm.upi.Bv3FS.logoImage;
                    UpiCircularImageView upiCircularImageView = (UpiCircularImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (upiCircularImageView != null) {
                        i10 = net.one97.paytm.upi.Bv3FS.nameInitials;
                        TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView3 != null) {
                            i10 = net.one97.paytm.upi.Bv3FS.payeeName;
                            TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView4 != null) {
                                i10 = net.one97.paytm.upi.Bv3FS.payeeVpa;
                                TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView5 != null) {
                                    i10 = net.one97.paytm.upi.Bv3FS.paymentTitle;
                                    TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView6 != null) {
                                        i10 = net.one97.paytm.upi.Bv3FS.proceedButton;
                                        TextView textView7 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView7 != null) {
                                            i10 = net.one97.paytm.upi.Bv3FS.validityText;
                                            TextView textView8 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView8 != null) {
                                                return new U080F((ConstraintLayout) view, textView, viewEszJ2B0a, imageView, textView2, upiCircularImageView, textView3, textView4, textView5, textView6, textView7, textView8);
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

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
