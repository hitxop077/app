package net.one97.paytm.moneytransfer.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd implements qxqs40.MY3jR {
    public final TextView dNE3s;
    public final LNd998w fdmP9GD;
    public final TextView gmzPK;
    public final FrameLayout njNibPNp;
    public final FrameLayout pz7TsV;
    public final ImageView vo5p9AUA;
    public final ConstraintLayout vskcqLTQ;
    public final LNd998w xINpNt2d;
    public final LNd998w zYD7SXW6;

    public N1vNRFSd(FrameLayout frameLayout, ImageView imageView, TextView textView, LNd998w lNd998w, LNd998w lNd998w2, LNd998w lNd998w3, ConstraintLayout constraintLayout, FrameLayout frameLayout2, TextView textView2) {
        this.njNibPNp = frameLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = textView;
        this.zYD7SXW6 = lNd998w;
        this.xINpNt2d = lNd998w2;
        this.fdmP9GD = lNd998w3;
        this.vskcqLTQ = constraintLayout;
        this.pz7TsV = frameLayout2;
        this.dNE3s = textView2;
    }

    public static N1vNRFSd eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.backButton;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.cardLabel;
            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.moneytransfer.O5Z56VT6.item_1))) != null) {
                LNd998w lNd998wEszJ2B0a = LNd998w.eszJ2B0a(viewEszJ2B0a);
                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.item_2;
                View viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (viewEszJ2B0a2 != null) {
                    LNd998w lNd998wEszJ2B0a2 = LNd998w.eszJ2B0a(viewEszJ2B0a2);
                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.item_3;
                    View viewEszJ2B0a3 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (viewEszJ2B0a3 != null) {
                        LNd998w lNd998wEszJ2B0a3 = LNd998w.eszJ2B0a(viewEszJ2B0a3);
                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.listHolderDummy;
                        ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (constraintLayout != null) {
                            FrameLayout frameLayout = (FrameLayout) view;
                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tv_page_name;
                            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView2 != null) {
                                return new N1vNRFSd(frameLayout, imageView, textView, lNd998wEszJ2B0a, lNd998wEszJ2B0a2, lNd998wEszJ2B0a3, constraintLayout, frameLayout, textView2);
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
    public FrameLayout getRoot() {
        return this.njNibPNp;
    }
}
