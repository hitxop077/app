package net.one97.paytm.searchv2.model;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public final AAnYcst aXYSYCVY;
    public final HashMap eszJ2B0a;

    public MY3jR(HashMap itemsByType, AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(itemsByType, "itemsByType");
        this.eszJ2B0a = itemsByType;
        this.aXYSYCVY = aAnYcst;
    }

    public final AAnYcst aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY;
    }

    public final HashMap eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        AAnYcst aAnYcst = this.aXYSYCVY;
        return iHashCode + (aAnYcst == null ? 0 : aAnYcst.hashCode());
    }

    public String toString() {
        return "MtSearchMapperPayload(itemsByType=" + this.eszJ2B0a + ", titleOverride=" + this.aXYSYCVY + ")";
    }
}
