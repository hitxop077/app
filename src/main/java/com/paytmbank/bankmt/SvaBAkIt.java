package com.paytmbank.bankmt;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class SvaBAkIt implements qxqs40.MY3jR {
    public final ConstraintLayout njNibPNp;
    public final FragmentContainerView vo5p9AUA;

    public SvaBAkIt(ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = fragmentContainerView;
    }

    public static SvaBAkIt aXYSYCVY(LayoutInflater layoutInflater) {
        return eLbhX59K(layoutInflater, null, false);
    }

    public static SvaBAkIt eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(BgOcqi.bank_mt_activity_lyt_post_payment, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return zDWsfFRp(viewInflate);
    }

    public static SvaBAkIt zDWsfFRp(View view) {
        int i10 = CWlPQz9u.fragmentContainerView;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (fragmentContainerView != null) {
            return new SvaBAkIt((ConstraintLayout) view, fragmentContainerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
