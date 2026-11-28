package net.one97.paytm.upi.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class ItX6BnZf implements qxqs40.MY3jR {
    public final TextView ca3iT;
    public final TextView dNE3s;
    public final p394mp.JmXmcSi fdmP9GD;
    public final TextView gmzPK;
    public final TextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final LottieAnimationView pz7TsV;
    public final AppCompatCheckBox vo5p9AUA;
    public final RecyclerView vskcqLTQ;
    public final XR9Xco xINpNt2d;
    public final ImageView zYD7SXW6;
    public final TextView zigsCJW;

    public ItX6BnZf(ConstraintLayout constraintLayout, AppCompatCheckBox appCompatCheckBox, TextView textView, ImageView imageView, XR9Xco xR9Xco, p394mp.JmXmcSi jmXmcSi, RecyclerView recyclerView, LottieAnimationView lottieAnimationView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = appCompatCheckBox;
        this.gmzPK = textView;
        this.zYD7SXW6 = imageView;
        this.xINpNt2d = xR9Xco;
        this.fdmP9GD = jmXmcSi;
        this.vskcqLTQ = recyclerView;
        this.pz7TsV = lottieAnimationView;
        this.dNE3s = textView2;
        this.i2VlO = textView3;
        this.zigsCJW = textView4;
        this.ca3iT = textView5;
    }

    public static ItX6BnZf eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = net.one97.paytm.upi.Bv3FS.aadhaar_consent;
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (appCompatCheckBox != null) {
            i10 = net.one97.paytm.upi.Bv3FS.aadhaar_user_consent_details;
            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                i10 = net.one97.paytm.upi.Bv3FS.backButton;
                ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.caution_pop_up_id))) != null) {
                    XR9Xco xR9XcoEszJ2B0a = XR9Xco.eszJ2B0a(viewEszJ2B0a);
                    i10 = net.one97.paytm.upi.Bv3FS.layoutUpiLogo;
                    View viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (viewEszJ2B0a2 != null) {
                        p394mp.JmXmcSi jmXmcSiEszJ2B0a = p394mp.JmXmcSi.eszJ2B0a(viewEszJ2B0a2);
                        i10 = net.one97.paytm.upi.Bv3FS.pin_option_recyclerview;
                        RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (recyclerView != null) {
                            i10 = net.one97.paytm.upi.Bv3FS.progress;
                            LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (lottieAnimationView != null) {
                                i10 = net.one97.paytm.upi.Bv3FS.resetPinProceed;
                                TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView2 != null) {
                                    i10 = net.one97.paytm.upi.Bv3FS.title;
                                    TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView3 != null) {
                                        i10 = net.one97.paytm.upi.Bv3FS.tv_pin_reset_note;
                                        TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView4 != null) {
                                            i10 = net.one97.paytm.upi.Bv3FS.tv_remember_old_pin;
                                            TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView5 != null) {
                                                return new ItX6BnZf((ConstraintLayout) view, appCompatCheckBox, textView, imageView, xR9XcoEszJ2B0a, jmXmcSiEszJ2B0a, recyclerView, lottieAnimationView, textView2, textView3, textView4, textView5);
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
