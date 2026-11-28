package Li;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import net.one97.paytm.design.element.PaytmTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd implements qxqs40.MY3jR {
    public final PaytmTextView fdmP9GD;
    public final PaytmTextView gmzPK;
    public final FrameLayout njNibPNp;
    public final View vo5p9AUA;
    public final PaytmTextView xINpNt2d;
    public final PaytmTextView zYD7SXW6;

    public N1vNRFSd(FrameLayout frameLayout, View view, PaytmTextView paytmTextView, PaytmTextView paytmTextView2, PaytmTextView paytmTextView3, PaytmTextView paytmTextView4) {
        this.njNibPNp = frameLayout;
        this.vo5p9AUA = view;
        this.gmzPK = paytmTextView;
        this.zYD7SXW6 = paytmTextView2;
        this.xINpNt2d = paytmTextView3;
        this.fdmP9GD = paytmTextView4;
    }

    public static N1vNRFSd eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.fragment_phoenix_dialog, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static N1vNRFSd eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.background_view;
        View viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a != null) {
            i10 = net.one97.paytm.phoenix.AXWzg4r.message_text_view;
            PaytmTextView paytmTextView = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (paytmTextView != null) {
                i10 = net.one97.paytm.phoenix.AXWzg4r.negative_button;
                PaytmTextView paytmTextView2 = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (paytmTextView2 != null) {
                    i10 = net.one97.paytm.phoenix.AXWzg4r.positive_button;
                    PaytmTextView paytmTextView3 = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (paytmTextView3 != null) {
                        i10 = net.one97.paytm.phoenix.AXWzg4r.title_text_view;
                        PaytmTextView paytmTextView4 = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (paytmTextView4 != null) {
                            return new N1vNRFSd((FrameLayout) view, viewEszJ2B0a, paytmTextView, paytmTextView2, paytmTextView3, paytmTextView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.njNibPNp;
    }
}
