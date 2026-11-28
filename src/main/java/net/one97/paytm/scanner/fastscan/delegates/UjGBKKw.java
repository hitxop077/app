package net.one97.paytm.scanner.fastscan.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.fastscan.view.ScanViewDelegate;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class UjGBKKw {
    public final net.one97.paytm.scanner.fastscan.AXWzg4r eszJ2B0a;

    public UjGBKKw(net.one97.paytm.scanner.fastscan.AXWzg4r fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.eszJ2B0a = fragment;
    }

    public static final HTDmd zDWsfFRp(View v10, HTDmd insets) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        int iAXYSYCVY = HTDmd.VI3TfJlk.aXYSYCVY() | HTDmd.VI3TfJlk.oZ7qYn();
        v10.setBackgroundColor(p497q7.SFMiYa.QR_KEY_BLACK);
        v10.setPadding(v10.getPaddingLeft(), insets.osx7Pl0E(iAXYSYCVY).aXYSYCVY, v10.getPaddingRight(), insets.osx7Pl0E(iAXYSYCVY).zDWsfFRp);
        return HTDmd.aXYSYCVY;
    }

    public final ScanViewDelegate aXYSYCVY(LayoutInflater inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        System.currentTimeMillis();
        ScanViewDelegate scanViewDelegateQLLw0g = net.one97.paytm.scanner.utils.O5Z56VT6.eszJ2B0a.qLLw0g();
        if (scanViewDelegateQLLw0g == null || !scanViewDelegateQLLw0g.d3penA()) {
            scanViewDelegateQLLw0g = new ScanViewDelegate(inflater);
        }
        ViewGroup viewGroupBsO5Vo = scanViewDelegateQLLw0g.bsO5Vo();
        if ((viewGroupBsO5Vo != null ? viewGroupBsO5Vo.getParent() : null) != null) {
            ViewGroup viewGroupBsO5Vo2 = scanViewDelegateQLLw0g.bsO5Vo();
            if (viewGroupBsO5Vo2 != null) {
                viewGroupBsO5Vo2.hashCode();
            }
            Ac.HicDZW.eLbhX59K("AbstractFastScanFragment:ViewObject Object: Parent was found: Creating new");
            ScanViewDelegate scanViewDelegate = new ScanViewDelegate(inflater);
            Ac.HicDZW.zDWsfFRp(new IllegalStateException("Parent already present for BaseScanFragment's View: " + (viewGroupBsO5Vo2 != null ? viewGroupBsO5Vo2.getParent() : null)));
            scanViewDelegateQLLw0g = scanViewDelegate;
        }
        System.currentTimeMillis();
        return scanViewDelegateQLLw0g;
    }

    public final void eLbhX59K(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        B7egvu.oG3PNj(view, new androidx.core.view.RNKsLmd() { // from class: net.one97.paytm.scanner.fastscan.delegates.I1KGSb0S
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view2, HTDmd hTDmd) {
                return UjGBKKw.zDWsfFRp(view2, hTDmd);
            }
        });
    }
}
