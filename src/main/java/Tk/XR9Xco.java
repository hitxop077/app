package Tk;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XR9Xco implements qxqs40.MY3jR {
    public final TextView fdmP9GD;
    public final LinearLayout gmzPK;
    public final LinearLayout njNibPNp;
    public final LinearLayout vo5p9AUA;
    public final TextView xINpNt2d;
    public final TextView zYD7SXW6;

    public XR9Xco(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TextView textView2, TextView textView3) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = linearLayout2;
        this.gmzPK = linearLayout3;
        this.zYD7SXW6 = textView;
        this.xINpNt2d = textView2;
        this.fdmP9GD = textView3;
    }

    public static XR9Xco eszJ2B0a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i10 = Sk.N1vNRFSd.llValue;
        LinearLayout linearLayout2 = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (linearLayout2 != null) {
            i10 = Sk.N1vNRFSd.tvSubText;
            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                i10 = Sk.N1vNRFSd.tvTitle;
                TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView2 != null) {
                    i10 = Sk.N1vNRFSd.tvValue;
                    TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView3 != null) {
                        return new XR9Xco(linearLayout, linearLayout, linearLayout2, textView, textView2, textView3);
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
