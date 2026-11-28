package Li;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.design.element.PaytmCheckBox;
import net.one97.paytm.design.element.PaytmTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 implements qxqs40.MY3jR {
    public final PaytmCheckBox gmzPK;
    public final ConstraintLayout njNibPNp;
    public final PaytmButton vo5p9AUA;
    public final PaytmTextView xINpNt2d;
    public final PaytmButton zYD7SXW6;

    public W7Cnq5(ConstraintLayout constraintLayout, PaytmButton paytmButton, PaytmCheckBox paytmCheckBox, PaytmButton paytmButton2, PaytmTextView paytmTextView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = paytmButton;
        this.gmzPK = paytmCheckBox;
        this.zYD7SXW6 = paytmButton2;
        this.xINpNt2d = paytmTextView;
    }

    public static W7Cnq5 eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.ph5_domain_control_layout, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static W7Cnq5 eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.btDialogButton;
        PaytmButton paytmButton = (PaytmButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (paytmButton != null) {
            i10 = net.one97.paytm.phoenix.AXWzg4r.checkBox;
            PaytmCheckBox paytmCheckBox = (PaytmCheckBox) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (paytmCheckBox != null) {
                i10 = net.one97.paytm.phoenix.AXWzg4r.tvCancelText;
                PaytmButton paytmButton2 = (PaytmButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (paytmButton2 != null) {
                    i10 = net.one97.paytm.phoenix.AXWzg4r.tvDialogText;
                    PaytmTextView paytmTextView = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (paytmTextView != null) {
                        return new W7Cnq5((ConstraintLayout) view, paytmButton, paytmCheckBox, paytmButton2, paytmTextView);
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
