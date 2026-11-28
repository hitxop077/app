package Li;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.design.element.PaytmTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HicDZW implements qxqs40.MY3jR {
    public final PaytmTextView fdmP9GD;
    public final AppCompatImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final PaytmButton vo5p9AUA;
    public final PaytmTextView xINpNt2d;
    public final AppCompatImageView zYD7SXW6;

    public HicDZW(ConstraintLayout constraintLayout, PaytmButton paytmButton, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, PaytmTextView paytmTextView, PaytmTextView paytmTextView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = paytmButton;
        this.gmzPK = appCompatImageView;
        this.zYD7SXW6 = appCompatImageView2;
        this.xINpNt2d = paytmTextView;
        this.fdmP9GD = paytmTextView2;
    }

    public static HicDZW eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.ph5_error_screen_layout, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static HicDZW eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.btRetryButton;
        PaytmButton paytmButton = (PaytmButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (paytmButton != null) {
            i10 = net.one97.paytm.phoenix.AXWzg4r.ivErrorBackArrow;
            AppCompatImageView appCompatImageView = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (appCompatImageView != null) {
                i10 = net.one97.paytm.phoenix.AXWzg4r.ivErrorImage;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (appCompatImageView2 != null) {
                    i10 = net.one97.paytm.phoenix.AXWzg4r.tvBottomErrorText;
                    PaytmTextView paytmTextView = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (paytmTextView != null) {
                        i10 = net.one97.paytm.phoenix.AXWzg4r.tvTopErrorText;
                        PaytmTextView paytmTextView2 = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (paytmTextView2 != null) {
                            return new HicDZW((ConstraintLayout) view, paytmButton, appCompatImageView, appCompatImageView2, paytmTextView, paytmTextView2);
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
