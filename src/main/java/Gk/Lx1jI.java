package Gk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Lx1jI {
    public final boolean aXYSYCVY;
    public final Object eLbhX59K;
    public final int eszJ2B0a;

    public Lx1jI(int i10, boolean z10, Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = z10;
        this.eLbhX59K = data;
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return this.eszJ2B0a == lx1jI.eszJ2B0a && this.aXYSYCVY == lx1jI.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, lx1jI.eLbhX59K);
    }

    public final Object eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "UpiPluginBankLAPViewTypeData(viewType=" + this.eszJ2B0a + ", visibility=" + this.aXYSYCVY + ", data=" + this.eLbhX59K + ")";
    }
}
