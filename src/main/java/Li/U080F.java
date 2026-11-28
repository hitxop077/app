package Li;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.design.element.PaytmRadioButton;
import net.one97.paytm.design.element.PaytmSeparator;
import net.one97.paytm.design.element.PaytmTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class U080F implements qxqs40.MY3jR {
    public final PaytmSeparator fdmP9GD;
    public final PaytmTextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final PaytmRadioButton vo5p9AUA;
    public final PaytmTextView xINpNt2d;
    public final PaytmTextView zYD7SXW6;

    public U080F(ConstraintLayout constraintLayout, PaytmRadioButton paytmRadioButton, PaytmTextView paytmTextView, PaytmTextView paytmTextView2, PaytmTextView paytmTextView3, PaytmSeparator paytmSeparator) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = paytmRadioButton;
        this.gmzPK = paytmTextView;
        this.zYD7SXW6 = paytmTextView2;
        this.xINpNt2d = paytmTextView3;
        this.fdmP9GD = paytmSeparator;
    }

    public static U080F eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.ph5_phoenix_address_row, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static U080F eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.radioButton;
        PaytmRadioButton paytmRadioButton = (PaytmRadioButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (paytmRadioButton != null) {
            i10 = net.one97.paytm.phoenix.AXWzg4r.tvAddressTitle;
            PaytmTextView paytmTextView = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (paytmTextView != null) {
                i10 = net.one97.paytm.phoenix.AXWzg4r.tvEditAddress;
                PaytmTextView paytmTextView2 = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (paytmTextView2 != null) {
                    i10 = net.one97.paytm.phoenix.AXWzg4r.tvSavedAddress;
                    PaytmTextView paytmTextView3 = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (paytmTextView3 != null) {
                        i10 = net.one97.paytm.phoenix.AXWzg4r.view;
                        PaytmSeparator paytmSeparator = (PaytmSeparator) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (paytmSeparator != null) {
                            return new U080F((ConstraintLayout) view, paytmRadioButton, paytmTextView, paytmTextView2, paytmTextView3, paytmSeparator);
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
