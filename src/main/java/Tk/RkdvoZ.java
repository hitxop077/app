package Tk;

import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RkdvoZ implements qxqs40.MY3jR {
    public final View gmzPK;
    public final LinearLayout njNibPNp;
    public final LinearLayout vo5p9AUA;
    public final View zYD7SXW6;

    public RkdvoZ(LinearLayout linearLayout, LinearLayout linearLayout2, View view, View view2) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = linearLayout2;
        this.gmzPK = view;
        this.zYD7SXW6 = view2;
    }

    public static RkdvoZ eszJ2B0a(View view) {
        View viewEszJ2B0a;
        LinearLayout linearLayout = (LinearLayout) view;
        int i10 = Sk.N1vNRFSd.rel_dark_blue;
        View viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a2 == null || (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.rel_light_blue))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
        }
        return new RkdvoZ(linearLayout, linearLayout, viewEszJ2B0a2, viewEszJ2B0a);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
