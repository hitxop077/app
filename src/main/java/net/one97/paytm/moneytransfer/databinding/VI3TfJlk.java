package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.design.v3.components.PaytmRadioButtonV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class VI3TfJlk implements qxqs40.MY3jR {
    public final PaytmRadioButtonV3 gmzPK;
    public final ConstraintLayout njNibPNp;
    public final View vo5p9AUA;

    public VI3TfJlk(ConstraintLayout constraintLayout, View view, PaytmRadioButtonV3 paytmRadioButtonV3) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = view;
        this.gmzPK = paytmRadioButtonV3;
    }

    public static VI3TfJlk eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.payment_reason_item_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static VI3TfJlk eszJ2B0a(View view) {
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.divider;
        View viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a != null) {
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.rbReasons;
            PaytmRadioButtonV3 paytmRadioButtonV3 = (PaytmRadioButtonV3) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (paytmRadioButtonV3 != null) {
                return new VI3TfJlk((ConstraintLayout) view, viewEszJ2B0a, paytmRadioButtonV3);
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
