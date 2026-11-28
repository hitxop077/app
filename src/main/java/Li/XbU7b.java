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
public final class XbU7b implements qxqs40.MY3jR {
    public final PaytmButton gmzPK;
    public final ConstraintLayout njNibPNp;
    public final PaytmButton vo5p9AUA;
    public final PaytmTextView xINpNt2d;
    public final AppCompatImageView zYD7SXW6;

    public XbU7b(ConstraintLayout constraintLayout, PaytmButton paytmButton, PaytmButton paytmButton2, AppCompatImageView appCompatImageView, PaytmTextView paytmTextView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = paytmButton;
        this.gmzPK = paytmButton2;
        this.zYD7SXW6 = appCompatImageView;
        this.xINpNt2d = paytmTextView;
    }

    public static XbU7b eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.fragment_proceed_to_error_bottom_sheet, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static XbU7b eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.btnNo;
        PaytmButton paytmButton = (PaytmButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (paytmButton != null) {
            i10 = net.one97.paytm.phoenix.AXWzg4r.btnYes;
            PaytmButton paytmButton2 = (PaytmButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (paytmButton2 != null) {
                i10 = net.one97.paytm.phoenix.AXWzg4r.ivProceedToError;
                AppCompatImageView appCompatImageView = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (appCompatImageView != null) {
                    i10 = net.one97.paytm.phoenix.AXWzg4r.tvProceedToErrorHeader;
                    PaytmTextView paytmTextView = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (paytmTextView != null) {
                        return new XbU7b((ConstraintLayout) view, paytmButton, paytmButton2, appCompatImageView, paytmTextView);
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
