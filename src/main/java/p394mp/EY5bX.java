package p394mp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import p363lp.N1vNRFSd;
import p363lp.XbU7b;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class EY5bX implements MY3jR {
    public final TextView gmzPK;
    public final RelativeLayout njNibPNp;
    public final RelativeLayout vo5p9AUA;

    public EY5bX(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = relativeLayout2;
        this.gmzPK = textView;
    }

    public static EY5bX eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(XbU7b.upi_plugin_lap_other_header, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static EY5bX eszJ2B0a(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i10 = N1vNRFSd.otherBankTitle;
        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            return new EY5bX(relativeLayout, relativeLayout, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.njNibPNp;
    }
}
