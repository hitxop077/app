package Z9;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH {
    public final ArrayList aXYSYCVY;
    public final LinkedHashSet eszJ2B0a;

    public JQAVH(LinkedHashSet methods, ArrayList symbols) {
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(symbols, "symbols");
        this.eszJ2B0a = methods;
        this.aXYSYCVY = symbols;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, jqavh.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jqavh.aXYSYCVY);
    }

    public final int hashCode() {
        return this.aXYSYCVY.hashCode() + (this.eszJ2B0a.hashCode() * 31);
    }

    public final String toString() {
        return "RegionAnalysis(methods=" + this.eszJ2B0a + ", symbols=" + this.aXYSYCVY + ")";
    }
}
