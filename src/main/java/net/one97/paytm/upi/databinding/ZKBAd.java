package net.one97.paytm.upi.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class ZKBAd implements qxqs40.MY3jR {
    public final RecyclerView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final Button vo5p9AUA;
    public final TextView xINpNt2d;
    public final TextView zYD7SXW6;

    public ZKBAd(ConstraintLayout constraintLayout, Button button, RecyclerView recyclerView, TextView textView, TextView textView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = button;
        this.gmzPK = recyclerView;
        this.zYD7SXW6 = textView;
        this.xINpNt2d = textView2;
    }

    public static ZKBAd eszJ2B0a(View view) {
        int i10 = net.one97.paytm.upi.Bv3FS.addBankButton;
        Button button = (Button) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (button != null) {
            i10 = net.one97.paytm.upi.Bv3FS.allBankList;
            RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (recyclerView != null) {
                i10 = net.one97.paytm.upi.Bv3FS.description;
                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    i10 = net.one97.paytm.upi.Bv3FS.title;
                    TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView2 != null) {
                        return new ZKBAd((ConstraintLayout) view, button, recyclerView, textView, textView2);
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
