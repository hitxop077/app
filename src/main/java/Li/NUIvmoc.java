package Li;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.design.element.PaytmTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NUIvmoc implements qxqs40.MY3jR {
    public final PaytmTextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final PaytmButton vo5p9AUA;
    public final PaytmButton xINpNt2d;
    public final PaytmTextView zYD7SXW6;

    public NUIvmoc(ConstraintLayout constraintLayout, PaytmButton paytmButton, PaytmTextView paytmTextView, PaytmTextView paytmTextView2, PaytmButton paytmButton2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = paytmButton;
        this.gmzPK = paytmTextView;
        this.zYD7SXW6 = paytmTextView2;
        this.xINpNt2d = paytmButton2;
    }

    public static NUIvmoc eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.ph5_phoenix_revoke_consent_alert_dialog, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static NUIvmoc eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.btLogout;
        PaytmButton paytmButton = (PaytmButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (paytmButton != null) {
            i10 = net.one97.paytm.phoenix.AXWzg4r.revoke_header;
            PaytmTextView paytmTextView = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (paytmTextView != null) {
                i10 = net.one97.paytm.phoenix.AXWzg4r.revoke_sub_header;
                PaytmTextView paytmTextView2 = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (paytmTextView2 != null) {
                    i10 = net.one97.paytm.phoenix.AXWzg4r.tvRevokeCancelText;
                    PaytmButton paytmButton2 = (PaytmButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (paytmButton2 != null) {
                        return new NUIvmoc((ConstraintLayout) view, paytmButton, paytmTextView, paytmTextView2, paytmButton2);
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
