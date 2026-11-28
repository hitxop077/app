package androidx.compose.material;

import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AjKBk {
    public static final int aXYSYCVY = 0;
    public static final AjKBk eszJ2B0a = new AjKBk();

    public final BcXKTU eszJ2B0a(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11, int i12) {
        long jOZ7qYn;
        long j20;
        long jUTIfLNK0;
        long j21;
        long jUTIfLNK1;
        long j22;
        long jUTIfLNK2;
        long j23;
        long jUTIfLNK3;
        long j24;
        long jUTIfLNK4;
        long jZPJpxWz = (i12 & 1) != 0 ? AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYa, 6).zPJpxWz() : j10;
        if ((i12 & 2) != 0) {
            AL02fFI aL02fFI = AL02fFI.eszJ2B0a;
            jOZ7qYn = androidx.compose.ui.graphics.IvVqPzQ.oZ7qYn(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(aL02fFI.eszJ2B0a(sFMiYa, 6).rjljd6i(), U080F.eszJ2B0a.aXYSYCVY(sFMiYa, 6), 0.0f, 0.0f, 0.0f, 14, null), aL02fFI.eszJ2B0a(sFMiYa, 6).uYRSwDm());
        } else {
            jOZ7qYn = j11;
        }
        long jZPJpxWz2 = (i12 & 4) != 0 ? AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYa, 6).zPJpxWz() : j12;
        if ((i12 & 8) != 0) {
            long j25 = jZPJpxWz2;
            jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(j25, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
            j20 = j25;
        } else {
            j20 = jZPJpxWz2;
            jUTIfLNK0 = j13;
        }
        long jUTIfLNK5 = (i12 & 16) != 0 ? androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYa, 6).rjljd6i(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null) : j14;
        if ((i12 & 32) != 0) {
            long j26 = jUTIfLNK5;
            jUTIfLNK1 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(j26, 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
            j21 = j26;
        } else {
            j21 = jUTIfLNK5;
            jUTIfLNK1 = j15;
        }
        long jUTIfLNK6 = (i12 & 64) != 0 ? androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(Lx1jI.aXYSYCVY(j20, sFMiYa, (i10 >> 6) & 14), 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j16;
        if ((i12 & 128) != 0) {
            long j27 = j20;
            jUTIfLNK2 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(j27, 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
            j22 = j27;
        } else {
            j22 = j20;
            jUTIfLNK2 = j17;
        }
        if ((i12 & 256) != 0) {
            long j28 = jUTIfLNK6;
            jUTIfLNK3 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(j28, 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
            j23 = j28;
        } else {
            j23 = jUTIfLNK6;
            jUTIfLNK3 = j18;
        }
        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            long j29 = jUTIfLNK1;
            jUTIfLNK4 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(j29, 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
            j24 = j29;
        } else {
            j24 = jUTIfLNK1;
            jUTIfLNK4 = j19;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(436017687, i10, i11, "androidx.compose.material.SliderDefaults.colors (Slider.kt:500)");
        }
        XR9Xco xR9Xco = new XR9Xco(jZPJpxWz, jOZ7qYn, j22, jUTIfLNK0, j21, j24, j23, jUTIfLNK2, jUTIfLNK3, jUTIfLNK4, null);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return xR9Xco;
    }
}
