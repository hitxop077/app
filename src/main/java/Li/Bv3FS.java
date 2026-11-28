package Li;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.design.element.PaytmTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS implements qxqs40.MY3jR {
    public final PaytmTextView fdmP9GD;
    public final ImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final PaytmButton vo5p9AUA;
    public final PaytmTextView vskcqLTQ;
    public final PaytmTextView xINpNt2d;
    public final ImageView zYD7SXW6;

    public Bv3FS(ConstraintLayout constraintLayout, PaytmButton paytmButton, ImageView imageView, ImageView imageView2, PaytmTextView paytmTextView, PaytmTextView paytmTextView2, PaytmTextView paytmTextView3) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = paytmButton;
        this.gmzPK = imageView;
        this.zYD7SXW6 = imageView2;
        this.xINpNt2d = paytmTextView;
        this.fdmP9GD = paytmTextView2;
        this.vskcqLTQ = paytmTextView3;
    }

    public static Bv3FS eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.ph5_no_saved_address, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Bv3FS eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.btnAllow;
        PaytmButton paytmButton = (PaytmButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (paytmButton != null) {
            i10 = net.one97.paytm.phoenix.AXWzg4r.ivCross;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = net.one97.paytm.phoenix.AXWzg4r.ivNoSavedAddress;
                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView2 != null) {
                    i10 = net.one97.paytm.phoenix.AXWzg4r.tvAddNewAddress;
                    PaytmTextView paytmTextView = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (paytmTextView != null) {
                        i10 = net.one97.paytm.phoenix.AXWzg4r.tvFillAddress;
                        PaytmTextView paytmTextView2 = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (paytmTextView2 != null) {
                            i10 = net.one97.paytm.phoenix.AXWzg4r.tvNoSavedAddress;
                            PaytmTextView paytmTextView3 = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (paytmTextView3 != null) {
                                return new Bv3FS((ConstraintLayout) view, paytmButton, imageView, imageView2, paytmTextView, paytmTextView2, paytmTextView3);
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
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
