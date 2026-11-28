package net.one97.paytm.moneytransfer.databinding;

import android.view.View;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w implements qxqs40.MY3jR {
    public final View gmzPK;
    public final ShimmerFrameLayout njNibPNp;
    public final View vo5p9AUA;
    public final View xINpNt2d;
    public final View zYD7SXW6;

    public LNd998w(ShimmerFrameLayout shimmerFrameLayout, View view, View view2, View view3, View view4) {
        this.njNibPNp = shimmerFrameLayout;
        this.vo5p9AUA = view;
        this.gmzPK = view2;
        this.zYD7SXW6 = view3;
        this.xINpNt2d = view4;
    }

    public static LNd998w eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        View viewEszJ2B0a3;
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.view_1;
        View viewEszJ2B0a4 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a4 == null || (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.moneytransfer.O5Z56VT6.view_2))) == null || (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.moneytransfer.O5Z56VT6.view_3))) == null || (viewEszJ2B0a3 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.moneytransfer.O5Z56VT6.view_7))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
        }
        return new LNd998w((ShimmerFrameLayout) view, viewEszJ2B0a4, viewEszJ2B0a, viewEszJ2B0a2, viewEszJ2B0a3);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ShimmerFrameLayout getRoot() {
        return this.njNibPNp;
    }
}
