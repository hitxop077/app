package p072c8;

import android.view.View;
import com.paytmbank.contactDiscovery.utils.PBShimmerFrameLayout;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w implements MY3jR {
    public final View gmzPK;
    public final PBShimmerFrameLayout njNibPNp;
    public final View vo5p9AUA;
    public final PBShimmerFrameLayout zYD7SXW6;

    public LNd998w(PBShimmerFrameLayout pBShimmerFrameLayout, View view, View view2, PBShimmerFrameLayout pBShimmerFrameLayout2) {
        this.njNibPNp = pBShimmerFrameLayout;
        this.vo5p9AUA = view;
        this.gmzPK = view2;
        this.zYD7SXW6 = pBShimmerFrameLayout2;
    }

    public static LNd998w eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = QLaNltKD.item_1;
        View viewEszJ2B0a2 = AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a2 == null || (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = QLaNltKD.item_2))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
        }
        PBShimmerFrameLayout pBShimmerFrameLayout = (PBShimmerFrameLayout) view;
        return new LNd998w(pBShimmerFrameLayout, viewEszJ2B0a2, viewEszJ2B0a, pBShimmerFrameLayout);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public PBShimmerFrameLayout getRoot() {
        return this.njNibPNp;
    }
}
