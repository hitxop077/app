package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.Guideline;
import net.one97.paytm.common.widgets.CircularImageView;
import net.one97.paytm.design.v3.components.PaytmButtonV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class JmXmcSi implements qxqs40.MY3jR {
    public final ImageView bBHqyf;
    public final TextView cOkM2;
    public final CircularImageView ca3iT;
    public final Guideline dNE3s;
    public final View fdmP9GD;
    public final PaytmButtonV3 gmzPK;
    public final TextView i2VlO;
    public final TextView lw3QOa;
    public final CardView njNibPNp;
    public final Guideline pz7TsV;
    public final TextView sRtu3PUY;
    public final Barrier vo5p9AUA;
    public final Guideline vskcqLTQ;
    public final CardView xINpNt2d;
    public final TextView xnFvJEz;
    public final TextView ytgMq;
    public final PaytmButtonV3 zYD7SXW6;
    public final ImageView zigsCJW;

    public JmXmcSi(CardView cardView, Barrier barrier, PaytmButtonV3 paytmButtonV3, PaytmButtonV3 paytmButtonV4, CardView cardView2, View view, Guideline guideline, Guideline guideline2, Guideline guideline3, TextView textView, ImageView imageView, CircularImageView circularImageView, ImageView imageView2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.njNibPNp = cardView;
        this.vo5p9AUA = barrier;
        this.gmzPK = paytmButtonV3;
        this.zYD7SXW6 = paytmButtonV4;
        this.xINpNt2d = cardView2;
        this.fdmP9GD = view;
        this.vskcqLTQ = guideline;
        this.pz7TsV = guideline2;
        this.dNE3s = guideline3;
        this.i2VlO = textView;
        this.zigsCJW = imageView;
        this.ca3iT = circularImageView;
        this.bBHqyf = imageView2;
        this.xnFvJEz = textView2;
        this.cOkM2 = textView3;
        this.sRtu3PUY = textView4;
        this.ytgMq = textView5;
        this.lw3QOa = textView6;
    }

    public static JmXmcSi eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.received_payment_request_item_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static JmXmcSi eszJ2B0a(View view) {
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.barrier_title;
        Barrier barrier = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (barrier != null) {
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.btDecline;
            PaytmButtonV3 paytmButtonV3 = (PaytmButtonV3) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (paytmButtonV3 != null) {
                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.btPay;
                PaytmButtonV3 paytmButtonV4 = (PaytmButtonV3) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (paytmButtonV4 != null) {
                    CardView cardView = (CardView) view;
                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.divider;
                    View viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (viewEszJ2B0a != null) {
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
                                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView != null) {
                                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.iv_more_icon;
                                        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (imageView != null) {
                                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.receiverIv;
                                            CircularImageView circularImageView = (CircularImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (circularImageView != null) {
                                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.receiverRoundBg;
                                                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (imageView2 != null) {
                                                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvAmount;
                                                    TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView2 != null) {
                                                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvExpireTime;
                                                        TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (textView3 != null) {
                                                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvRequestTime;
                                                            TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (textView4 != null) {
                                                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvUsername;
                                                                TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                if (textView5 != null) {
                                                                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvVpa;
                                                                    TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                    if (textView6 != null) {
                                                                        return new JmXmcSi(cardView, barrier, paytmButtonV3, paytmButtonV4, cardView, viewEszJ2B0a, guideline, guideline2, guideline3, textView, imageView, circularImageView, imageView2, textView2, textView3, textView4, textView5, textView6);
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
