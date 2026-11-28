package net.one97.paytm.upi.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AliKj1I implements qxqs40.MY3jR {
    public final TextView dNE3s;
    public final View fdmP9GD;
    public final Button gmzPK;
    public final TextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final Guideline pz7TsV;
    public final Button vo5p9AUA;
    public final Guideline vskcqLTQ;
    public final LottieAnimationView xINpNt2d;
    public final Guideline zYD7SXW6;

    public AliKj1I(ConstraintLayout constraintLayout, Button button, Button button2, Guideline guideline, LottieAnimationView lottieAnimationView, View view, Guideline guideline2, Guideline guideline3, TextView textView, TextView textView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = button;
        this.gmzPK = button2;
        this.zYD7SXW6 = guideline;
        this.xINpNt2d = lottieAnimationView;
        this.fdmP9GD = view;
        this.vskcqLTQ = guideline2;
        this.pz7TsV = guideline3;
        this.dNE3s = textView;
        this.i2VlO = textView2;
    }

    public static AliKj1I eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = net.one97.paytm.upi.Bv3FS.btBack;
        Button button = (Button) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (button != null) {
            i10 = net.one97.paytm.upi.Bv3FS.btCancel;
            Button button2 = (Button) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (button2 != null) {
                i10 = net.one97.paytm.upi.Bv3FS.ending_guide;
                Guideline guideline = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (guideline != null) {
                    i10 = net.one97.paytm.upi.Bv3FS.ivRedirectLogo;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (lottieAnimationView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.line))) != null) {
                        i10 = net.one97.paytm.upi.Bv3FS.staring_guide;
                        Guideline guideline2 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (guideline2 != null) {
                            i10 = net.one97.paytm.upi.Bv3FS.top_guide;
                            Guideline guideline3 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (guideline3 != null) {
                                i10 = net.one97.paytm.upi.Bv3FS.tvHeading;
                                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView != null) {
                                    i10 = net.one97.paytm.upi.Bv3FS.tvSubHeading;
                                    TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView2 != null) {
                                        return new AliKj1I((ConstraintLayout) view, button, button2, guideline, lottieAnimationView, viewEszJ2B0a, guideline2, guideline3, textView, textView2);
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
