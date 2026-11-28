package Z9;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class UWnL2i {
    public final ArrayList aXYSYCVY;
    public final Regex eszJ2B0a;

    public UWnL2i(Regex symbolRegex, ArrayList anchors) {
        Intrinsics.checkNotNullParameter(symbolRegex, "symbolRegex");
        Intrinsics.checkNotNullParameter(anchors, "anchors");
        this.eszJ2B0a = symbolRegex;
        this.aXYSYCVY = anchors;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UWnL2i)) {
            return false;
        }
        UWnL2i uWnL2i = (UWnL2i) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, uWnL2i.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, uWnL2i.aXYSYCVY);
    }

    public final int hashCode() {
        return Integer.hashCode(2) + ((this.aXYSYCVY.hashCode() + (this.eszJ2B0a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Rp7Sig(symbolRegex=" + this.eszJ2B0a + ", anchors=" + this.aXYSYCVY + ", minDistinctMethods=2)";
    }
}
