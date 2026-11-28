package p072c8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JnxaAci implements MY3jR {
    public final LinearLayout gmzPK;
    public final LinearLayout njNibPNp;
    public final W7Cnq5 vo5p9AUA;

    public JnxaAci(LinearLayout linearLayout, W7Cnq5 w7Cnq5, LinearLayout linearLayout2) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = w7Cnq5;
        this.gmzPK = linearLayout2;
    }

    public static JnxaAci aXYSYCVY(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(YcaGN.item_permission_lyt, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eLbhX59K(viewInflate);
    }

    public static JnxaAci eLbhX59K(View view) {
        int i10 = QLaNltKD.permission_card;
        View viewEszJ2B0a = AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new JnxaAci(linearLayout, W7Cnq5.aXYSYCVY(viewEszJ2B0a), linearLayout);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
