package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w implements qxqs40.MY3jR {
    public final RecyclerView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ComposeView vo5p9AUA;

    public LNd998w(ConstraintLayout constraintLayout, ComposeView composeView, RecyclerView recyclerView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = composeView;
        this.gmzPK = recyclerView;
    }

    public static LNd998w eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static LNd998w eszJ2B0a(View view) {
        int i10 = p760z3.Bv3FS.errorLytComposeContainer;
        ComposeView composeView = (ComposeView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (composeView != null) {
            i10 = p760z3.Bv3FS.rv_list;
            RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (recyclerView != null) {
                return new LNd998w((ConstraintLayout) view, composeView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static LNd998w zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(p760z3.VVpVRy.mt_new_fragment_recents, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
