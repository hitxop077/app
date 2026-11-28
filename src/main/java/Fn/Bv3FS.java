package Fn;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS {
    public final Long aXYSYCVY;
    public final String eLbhX59K;
    public final int eszJ2B0a;

    public Bv3FS(int i10, Long l10, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = l10;
        this.eLbhX59K = type;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bv3FS)) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        return this.eszJ2B0a == bv3FS.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, bv3FS.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, bv3FS.eLbhX59K);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
        Long l10 = this.aXYSYCVY;
        return ((iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "TooltipViewAddress(index=" + this.eszJ2B0a + ", viewId=" + this.aXYSYCVY + ", type=" + this.eLbhX59K + ")";
    }
}
