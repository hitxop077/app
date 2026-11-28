package p394mp;

import android.view.View;
import net.one97.paytm.pluginupi.common.widget.UpiPluginShimmerFrameLayout;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Jg4Z0Io9 implements MY3jR {
    public final UpiPluginShimmerFrameLayout gmzPK;
    public final UpiPluginShimmerFrameLayout njNibPNp;
    public final View vo5p9AUA;
    public final View xINpNt2d;
    public final View zYD7SXW6;

    public Jg4Z0Io9(UpiPluginShimmerFrameLayout upiPluginShimmerFrameLayout, View view, UpiPluginShimmerFrameLayout upiPluginShimmerFrameLayout2, View view2, View view3) {
        this.njNibPNp = upiPluginShimmerFrameLayout;
        this.vo5p9AUA = view;
        this.gmzPK = upiPluginShimmerFrameLayout2;
        this.zYD7SXW6 = view2;
        this.xINpNt2d = view3;
    }

    public static Jg4Z0Io9 eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = N1vNRFSd.circle;
        View viewEszJ2B0a2 = AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a2 != null) {
            UpiPluginShimmerFrameLayout upiPluginShimmerFrameLayout = (UpiPluginShimmerFrameLayout) view;
            i10 = N1vNRFSd.view_1;
            View viewEszJ2B0a3 = AAnYcst.eszJ2B0a(view, i10);
            if (viewEszJ2B0a3 != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = N1vNRFSd.view_2))) != null) {
                return new Jg4Z0Io9(upiPluginShimmerFrameLayout, viewEszJ2B0a2, upiPluginShimmerFrameLayout, viewEszJ2B0a3, viewEszJ2B0a);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public UpiPluginShimmerFrameLayout getRoot() {
        return this.njNibPNp;
    }
}
