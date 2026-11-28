package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class JQAVH implements qxqs40.MY3jR {
    public final TextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView vo5p9AUA;
    public final LottieAnimationView zYD7SXW6;

    public JQAVH(ConstraintLayout constraintLayout, TextView textView, TextView textView2, LottieAnimationView lottieAnimationView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = textView2;
        this.zYD7SXW6 = lottieAnimationView;
    }

    public static JQAVH eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.layout_proceed_button, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static JQAVH eszJ2B0a(View view) {
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.proceed;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.subText;
            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView2 != null) {
                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.upiLiteAnimation;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (lottieAnimationView != null) {
                    return new JQAVH((ConstraintLayout) view, textView, textView2, lottieAnimationView);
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
