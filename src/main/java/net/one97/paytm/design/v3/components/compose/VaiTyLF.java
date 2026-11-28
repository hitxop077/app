package net.one97.paytm.design.v3.components.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class VaiTyLF implements androidx.compose.ui.window.Gyx10a {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;

    public VaiTyLF(int i10, int i11, int i12) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
    }

    @Override // androidx.compose.ui.window.Gyx10a
    public long eszJ2B0a(fxz8mb.VI3TfJlk anchorBounds, long j10, fxz8mb.AXWzg4r layoutDirection, long j11) {
        Intrinsics.checkNotNullParameter(anchorBounds, "anchorBounds");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        return EY5bX.dUI84(this.eszJ2B0a, anchorBounds, j10, j11, this.aXYSYCVY, this.eLbhX59K, layoutDirection);
    }
}
