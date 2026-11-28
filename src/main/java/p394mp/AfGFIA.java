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
public final class AfGFIA implements MY3jR {
    public final TextView gmzPK;
    public final LinearLayout njNibPNp;
    public final LinearLayout vo5p9AUA;
    public final View zYD7SXW6;

    public AfGFIA(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, View view) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = linearLayout2;
        this.gmzPK = textView;
        this.zYD7SXW6 = view;
    }

    public static AfGFIA eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(XbU7b.upi_plugin_lap_popular_ifsc_cta, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static AfGFIA eszJ2B0a(View view) {
        View viewEszJ2B0a;
        LinearLayout linearLayout = (LinearLayout) view;
        int i10 = N1vNRFSd.tvIfscCode;
        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
        if (textView == null || (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = N1vNRFSd.viewBlankDivider))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
        }
        return new AfGFIA(linearLayout, linearLayout, textView, viewEszJ2B0a);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
