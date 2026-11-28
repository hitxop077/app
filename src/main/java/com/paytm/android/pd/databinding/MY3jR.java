package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements qxqs40.MY3jR {
    public final FrameLayout njNibPNp;
    public final FrameLayout vo5p9AUA;

    public MY3jR(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.njNibPNp = frameLayout;
        this.vo5p9AUA = frameLayout2;
    }

    public static MY3jR eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static MY3jR eszJ2B0a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new MY3jR(frameLayout, frameLayout);
    }

    public static MY3jR zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(p760z3.VVpVRy.activity_full_tomobile, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.njNibPNp;
    }
}
