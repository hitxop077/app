package coil.util;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk {
    public final boolean aXYSYCVY;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final coil.decode.Bv3FS ivfTYNl;
    public final int zDWsfFRp;

    public VI3TfJlk(boolean z10, boolean z11, boolean z12, int i10, coil.decode.Bv3FS bv3FS) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = z12;
        this.zDWsfFRp = i10;
        this.ivfTYNl = bv3FS;
    }

    public final coil.decode.Bv3FS aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final int eLbhX59K() {
        return this.zDWsfFRp;
    }

    public final boolean eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public final boolean zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ VI3TfJlk(boolean z10, boolean z11, boolean z12, int i10, coil.decode.Bv3FS bv3FS, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? true : z10, (i11 & 2) != 0 ? true : z11, (i11 & 4) != 0 ? true : z12, (i11 & 8) != 0 ? 4 : i10, (i11 & 16) != 0 ? coil.decode.Bv3FS.RESPECT_PERFORMANCE : bv3FS);
    }
}
