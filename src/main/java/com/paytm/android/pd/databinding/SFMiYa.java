package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytm.android.pd.tomobile.widgets.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class SFMiYa implements qxqs40.MY3jR {
    public final ShimmerFrameLayout gmzPK;
    public final ConstraintLayout njNibPNp;
    public final View vo5p9AUA;

    public SFMiYa(ConstraintLayout constraintLayout, View view, ShimmerFrameLayout shimmerFrameLayout) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = view;
        this.gmzPK = shimmerFrameLayout;
    }

    public static SFMiYa eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(p760z3.VVpVRy.mte_row_shimmer_layout_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static SFMiYa eszJ2B0a(View view) {
        int i10 = p760z3.Bv3FS.layout_shimmer;
        View viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a != null) {
            i10 = p760z3.Bv3FS.shimmer;
            ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (shimmerFrameLayout != null) {
                return new SFMiYa((ConstraintLayout) view, viewEszJ2B0a, shimmerFrameLayout);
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
