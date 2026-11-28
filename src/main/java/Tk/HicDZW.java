package Tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class HicDZW implements qxqs40.MY3jR {
    public final FrameLayout njNibPNp;
    public final FrameLayout vo5p9AUA;

    public HicDZW(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.njNibPNp = frameLayout;
        this.vo5p9AUA = frameLayout2;
    }

    public static HicDZW eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Sk.XbU7b.layout_cashback_card_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static HicDZW eszJ2B0a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new HicDZW(frameLayout, frameLayout);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.njNibPNp;
    }
}
