package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XR9Xco implements qxqs40.MY3jR {
    public final TextView bBHqyf;
    public final TextView ca3iT;
    public final TextView dNE3s;
    public final ImageView fdmP9GD;
    public final ImageView gmzPK;
    public final TextView i2VlO;
    public final LinearLayout njNibPNp;
    public final ConstraintLayout pz7TsV;
    public final ConstraintLayout vo5p9AUA;
    public final ConstraintLayout vskcqLTQ;
    public final TextView xINpNt2d;
    public final View xnFvJEz;
    public final ImageView zYD7SXW6;
    public final TextView zigsCJW;

    public XR9Xco(LinearLayout linearLayout, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, ImageView imageView3, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, View view) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = constraintLayout;
        this.gmzPK = imageView;
        this.zYD7SXW6 = imageView2;
        this.xINpNt2d = textView;
        this.fdmP9GD = imageView3;
        this.vskcqLTQ = constraintLayout2;
        this.pz7TsV = constraintLayout3;
        this.dNE3s = textView2;
        this.i2VlO = textView3;
        this.zigsCJW = textView4;
        this.ca3iT = textView5;
        this.bBHqyf = textView6;
        this.xnFvJEz = view;
    }

    public static XR9Xco eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.transaction_payment_request_item_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static XR9Xco eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.amount_container;
        ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (constraintLayout != null) {
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.ivStatusIcon;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.receiverIv;
                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView2 != null) {
                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.recurringStatus;
                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null) {
                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.recurringStatusIcon;
                        ImageView imageView3 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (imageView3 != null) {
                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.relativeLayout3;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (constraintLayout2 != null) {
                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.timestamp_container;
                                ConstraintLayout constraintLayout3 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (constraintLayout3 != null) {
                                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tv_amount;
                                    TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView2 != null) {
                                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tv_amount_indicator;
                                        TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView3 != null) {
                                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tv_status;
                                            TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView4 != null) {
                                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tv_timestamp;
                                                TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (textView5 != null) {
                                                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tv_transaction_title;
                                                    TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView6 != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.moneytransfer.O5Z56VT6.v_divider))) != null) {
                                                        return new XR9Xco((LinearLayout) view, constraintLayout, imageView, imageView2, textView, imageView3, constraintLayout2, constraintLayout3, textView2, textView3, textView4, textView5, textView6, viewEszJ2B0a);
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
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
