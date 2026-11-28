package Fh;

import Jg.UthFilterValue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XR9Xco {
    public final Boolean aXYSYCVY;
    public final String eLbhX59K;
    public final UthFilterValue eszJ2B0a;

    public XR9Xco(UthFilterValue uthFilterValue, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(uthFilterValue, "uthFilterValue");
        this.eszJ2B0a = uthFilterValue;
        this.aXYSYCVY = bool;
        this.eLbhX59K = str;
    }

    public final UthFilterValue aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final Boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XR9Xco)) {
            return false;
        }
        XR9Xco xR9Xco = (XR9Xco) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xR9Xco.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xR9Xco.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xR9Xco.eLbhX59K);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Boolean bool = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.eLbhX59K;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "SubFilterData(uthFilterValue=" + this.eszJ2B0a + ", isMultiSelect=" + this.aXYSYCVY + ", requestParam=" + this.eLbhX59K + ")";
    }
}
