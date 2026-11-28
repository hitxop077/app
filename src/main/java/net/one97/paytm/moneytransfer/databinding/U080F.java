package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class U080F implements qxqs40.MY3jR {
    public final TextView fdmP9GD;
    public final RecyclerView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ImageView vo5p9AUA;
    public final TextView xINpNt2d;
    public final TextView zYD7SXW6;

    public U080F(ConstraintLayout constraintLayout, ImageView imageView, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = recyclerView;
        this.zYD7SXW6 = textView;
        this.xINpNt2d = textView2;
        this.fdmP9GD = textView3;
    }

    public static U080F eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static U080F eszJ2B0a(View view) {
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.ivClose;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.rvReasons;
            RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (recyclerView != null) {
                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvHeader;
                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvReasonForDecline;
                    TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView2 != null) {
                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvSubHeader;
                        TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView3 != null) {
                            return new U080F((ConstraintLayout) view, imageView, recyclerView, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static U080F zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.payment_decline_options_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
