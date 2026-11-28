package p394mp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import p363lp.N1vNRFSd;
import p363lp.XbU7b;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Qq2TyU2J implements MY3jR {
    public final LinearLayout gmzPK;
    public final LinearLayout njNibPNp;
    public final LinearLayout vo5p9AUA;
    public final TextView zYD7SXW6;

    public Qq2TyU2J(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = linearLayout2;
        this.gmzPK = linearLayout3;
        this.zYD7SXW6 = textView;
    }

    public static Qq2TyU2J eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(XbU7b.upi_plugin_lap_popular, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Qq2TyU2J eszJ2B0a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i10 = N1vNRFSd.llPopularBank;
        LinearLayout linearLayout2 = (LinearLayout) AAnYcst.eszJ2B0a(view, i10);
        if (linearLayout2 != null) {
            i10 = N1vNRFSd.tvPopularBank;
            TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                return new Qq2TyU2J(linearLayout, linearLayout, linearLayout2, textView);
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
