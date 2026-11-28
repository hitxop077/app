package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class GMtmhHQ implements qxqs40.MY3jR {
    public final FrameLayout njNibPNp;
    public final FrameLayout vo5p9AUA;

    public GMtmhHQ(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.njNibPNp = frameLayout;
        this.vo5p9AUA = frameLayout2;
    }

    public static GMtmhHQ eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static GMtmhHQ eszJ2B0a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new GMtmhHQ(frameLayout, frameLayout);
    }

    public static GMtmhHQ zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.ipo_listing_activity, viewGroup, false);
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
