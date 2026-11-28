package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RNKsLmd implements qxqs40.MY3jR {
    public final CardView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView vo5p9AUA;

    public RNKsLmd(ConstraintLayout constraintLayout, TextView textView, CardView cardView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = cardView;
    }

    public static RNKsLmd eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.payment_day_mandate_item_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static RNKsLmd eszJ2B0a(View view) {
        int i10 = net.one97.paytm.upi.Bv3FS.dayNumber;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = net.one97.paytm.upi.Bv3FS.paymentDayCard;
            CardView cardView = (CardView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (cardView != null) {
                return new RNKsLmd((ConstraintLayout) view, textView, cardView);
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
