package weea2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;

    public HicDZW(String workSpecId, int i10, int i11) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        this.eszJ2B0a = workSpecId;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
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

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "SystemIdInfo(workSpecId=" + this.eszJ2B0a + ", generation=" + this.aXYSYCVY + ", systemId=" + this.eLbhX59K + ')';
    }
}
