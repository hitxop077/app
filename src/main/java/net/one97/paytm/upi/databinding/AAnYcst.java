package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst implements qxqs40.MY3jR {
    public final TextView bBHqyf;
    public final ConstraintLayout cOkM2;
    public final LottieAnimationView ca3iT;
    public final TextView dNE3s;
    public final TextView fdmP9GD;
    public final LottieAnimationView gmzPK;
    public final TextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final TextView vo5p9AUA;
    public final ImageView vskcqLTQ;
    public final ImageView xINpNt2d;
    public final ConstraintLayout xnFvJEz;
    public final ConstraintLayout zYD7SXW6;
    public final TextView zigsCJW;

    public AAnYcst(ConstraintLayout constraintLayout, TextView textView, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView2, ImageView imageView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, LottieAnimationView lottieAnimationView2, TextView textView7, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = lottieAnimationView;
        this.zYD7SXW6 = constraintLayout2;
        this.xINpNt2d = imageView;
        this.fdmP9GD = textView2;
        this.vskcqLTQ = imageView2;
        this.pz7TsV = textView3;
        this.dNE3s = textView4;
        this.i2VlO = textView5;
        this.zigsCJW = textView6;
        this.ca3iT = lottieAnimationView2;
        this.bBHqyf = textView7;
        this.xnFvJEz = constraintLayout3;
        this.cOkM2 = constraintLayout4;
    }

    public static AAnYcst eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static AAnYcst eszJ2B0a(View view) {
        int i10 = net.one97.paytm.upi.Bv3FS.loadingHeading;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = net.one97.paytm.upi.Bv3FS.loadingImage;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (lottieAnimationView != null) {
                i10 = net.one97.paytm.upi.Bv3FS.loadingView;
                ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (constraintLayout != null) {
                    i10 = net.one97.paytm.upi.Bv3FS.pinSetFailedBack;
                    ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (imageView != null) {
                        i10 = net.one97.paytm.upi.Bv3FS.pinSetFailedHeading;
                        TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            i10 = net.one97.paytm.upi.Bv3FS.pinSetFailedImage;
                            ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (imageView2 != null) {
                                i10 = net.one97.paytm.upi.Bv3FS.pinSetFailedPrimaryButton;
                                TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView3 != null) {
                                    i10 = net.one97.paytm.upi.Bv3FS.pinSetFailedSecondaryButton;
                                    TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView4 != null) {
                                        i10 = net.one97.paytm.upi.Bv3FS.pinSetFailedSubHeading;
                                        TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView5 != null) {
                                            i10 = net.one97.paytm.upi.Bv3FS.pinSetSuccessHeading;
                                            TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView6 != null) {
                                                i10 = net.one97.paytm.upi.Bv3FS.pinSetSuccessImage;
                                                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (lottieAnimationView2 != null) {
                                                    i10 = net.one97.paytm.upi.Bv3FS.pinSetSuccessSubheading;
                                                    TextView textView7 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView7 != null) {
                                                        i10 = net.one97.paytm.upi.Bv3FS.setPinFailedView;
                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (constraintLayout2 != null) {
                                                            i10 = net.one97.paytm.upi.Bv3FS.setPinSuccessView;
                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (constraintLayout3 != null) {
                                                                return new AAnYcst((ConstraintLayout) view, textView, lottieAnimationView, constraintLayout, imageView, textView2, imageView2, textView3, textView4, textView5, textView6, lottieAnimationView2, textView7, constraintLayout2, constraintLayout3);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static AAnYcst zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.activity_aotp_pin_set_status, viewGroup, false);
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
