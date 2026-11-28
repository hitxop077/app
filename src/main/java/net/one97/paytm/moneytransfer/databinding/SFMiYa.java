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
public final class SFMiYa implements qxqs40.MY3jR {
    public final ImageView fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final ConstraintLayout njNibPNp;
    public final LinearLayout pz7TsV;
    public final ConstraintLayout vo5p9AUA;
    public final ImageView vskcqLTQ;
    public final ConstraintLayout xINpNt2d;
    public final TextView zYD7SXW6;

    public SFMiYa(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, ConstraintLayout constraintLayout4, ImageView imageView, ImageView imageView2, LinearLayout linearLayout) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
        this.gmzPK = constraintLayout3;
        this.zYD7SXW6 = textView;
        this.xINpNt2d = constraintLayout4;
        this.fdmP9GD = imageView;
        this.vskcqLTQ = imageView2;
        this.pz7TsV = linearLayout;
    }

    public static SFMiYa eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static SFMiYa eszJ2B0a(View view) {
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.btBlockRequest;
        ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (constraintLayout != null) {
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.btOrderDetail;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (constraintLayout2 != null) {
                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.btOrderDetailTitle;
                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.cancelAttachment;
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (constraintLayout3 != null) {
                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.ivDecline;
                        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (imageView != null) {
                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.ivOrderDetailRequest;
                            ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (imageView2 != null) {
                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.linearLayout4;
                                LinearLayout linearLayout = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (linearLayout != null) {
                                    return new SFMiYa((ConstraintLayout) view, constraintLayout, constraintLayout2, textView, constraintLayout3, imageView, imageView2, linearLayout);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static SFMiYa zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.payment_action_sheet_layout, viewGroup, false);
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
