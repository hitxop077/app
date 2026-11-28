package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Guideline;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 implements qxqs40.MY3jR {
    public final TextView ca3iT;
    public final ImageView dNE3s;
    public final Guideline fdmP9GD;
    public final CardView gmzPK;
    public final TextView i2VlO;
    public final CardView njNibPNp;
    public final UpiCircularImageView pz7TsV;
    public final TextView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final Guideline xINpNt2d;
    public final Guideline zYD7SXW6;
    public final TextView zigsCJW;

    public RFQ3AA8(CardView cardView, TextView textView, CardView cardView2, Guideline guideline, Guideline guideline2, Guideline guideline3, TextView textView2, UpiCircularImageView upiCircularImageView, ImageView imageView, TextView textView3, TextView textView4, TextView textView5) {
        this.njNibPNp = cardView;
        this.vo5p9AUA = textView;
        this.gmzPK = cardView2;
        this.zYD7SXW6 = guideline;
        this.xINpNt2d = guideline2;
        this.fdmP9GD = guideline3;
        this.vskcqLTQ = textView2;
        this.pz7TsV = upiCircularImageView;
        this.dNE3s = imageView;
        this.i2VlO = textView3;
        this.zigsCJW = textView4;
        this.ca3iT = textView5;
    }

    public static RFQ3AA8 eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.blocked_user_item_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static RFQ3AA8 eszJ2B0a(View view) {
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.btUnblockUser;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            CardView cardView = (CardView) view;
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.glHorizontal;
            Guideline guideline = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (guideline != null) {
                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.glvertical;
                Guideline guideline2 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (guideline2 != null) {
                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.glverticalRight;
                    Guideline guideline3 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (guideline3 != null) {
                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.initialsTv;
                        TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.receiverIv;
                            UpiCircularImageView upiCircularImageView = (UpiCircularImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (upiCircularImageView != null) {
                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.receiverRoundBg;
                                ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (imageView != null) {
                                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvRequestTime;
                                    TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView3 != null) {
                                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvUsername;
                                        TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView4 != null) {
                                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvVpa;
                                            TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView5 != null) {
                                                return new RFQ3AA8(cardView, textView, cardView, guideline, guideline2, guideline3, textView2, upiCircularImageView, imageView, textView3, textView4, textView5);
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
    public CardView getRoot() {
        return this.njNibPNp;
    }
}
