package Fh;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class HicDZW {
    public final int aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;

    public HicDZW(String title, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.eszJ2B0a = title;
        this.aXYSYCVY = i10;
        this.eLbhX59K = z10;
    }

    public static /* synthetic */ HicDZW aXYSYCVY(HicDZW hicDZW, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = hicDZW.eszJ2B0a;
        }
        if ((i11 & 2) != 0) {
            i10 = hicDZW.aXYSYCVY;
        }
        if ((i11 & 4) != 0) {
            z10 = hicDZW.eLbhX59K;
        }
        return hicDZW.eszJ2B0a(str, i10, z10);
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, hicDZW.eszJ2B0a) && this.aXYSYCVY == hicDZW.aXYSYCVY && this.eLbhX59K == hicDZW.eLbhX59K;
    }

    public final HicDZW eszJ2B0a(String title, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new HicDZW(title, i10, z10);
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K);
    }

    public final boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "MainFilterData(title=" + this.eszJ2B0a + ", count=" + this.aXYSYCVY + ", isSelected=" + this.eLbhX59K + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
