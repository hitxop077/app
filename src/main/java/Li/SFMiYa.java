package Li;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.design.element.PaytmTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SFMiYa implements qxqs40.MY3jR {
    public final PaytmTextView fdmP9GD;
    public final ImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final PaytmTextView pz7TsV;
    public final PaytmButton vo5p9AUA;
    public final PaytmTextView vskcqLTQ;
    public final PaytmTextView xINpNt2d;
    public final RecyclerView zYD7SXW6;

    public SFMiYa(ConstraintLayout constraintLayout, PaytmButton paytmButton, ImageView imageView, RecyclerView recyclerView, PaytmTextView paytmTextView, PaytmTextView paytmTextView2, PaytmTextView paytmTextView3, PaytmTextView paytmTextView4) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = paytmButton;
        this.gmzPK = imageView;
        this.zYD7SXW6 = recyclerView;
        this.xINpNt2d = paytmTextView;
        this.fdmP9GD = paytmTextView2;
        this.vskcqLTQ = paytmTextView3;
        this.pz7TsV = paytmTextView4;
    }

    public static SFMiYa eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.ph5_phoenix_address_consent, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static SFMiYa eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.btnAllow;
        PaytmButton paytmButton = (PaytmButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (paytmButton != null) {
            i10 = net.one97.paytm.phoenix.AXWzg4r.ivCross;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = net.one97.paytm.phoenix.AXWzg4r.recyclerView;
                RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (recyclerView != null) {
                    i10 = net.one97.paytm.phoenix.AXWzg4r.tvAddNewAddress;
                    PaytmTextView paytmTextView = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (paytmTextView != null) {
                        i10 = net.one97.paytm.phoenix.AXWzg4r.tvAddSymbol;
                        PaytmTextView paytmTextView2 = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (paytmTextView2 != null) {
                            i10 = net.one97.paytm.phoenix.AXWzg4r.tvNewAddress;
                            PaytmTextView paytmTextView3 = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (paytmTextView3 != null) {
                                i10 = net.one97.paytm.phoenix.AXWzg4r.tvShowText;
                                PaytmTextView paytmTextView4 = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (paytmTextView4 != null) {
                                    return new SFMiYa((ConstraintLayout) view, paytmButton, imageView, recyclerView, paytmTextView, paytmTextView2, paytmTextView3, paytmTextView4);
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
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
