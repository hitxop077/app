package p217h2;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final Pair eszJ2B0a;

    public RFQ3AA8(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        this.eszJ2B0a = pair;
        this.aXYSYCVY = (String) pair.getFirst();
        this.eLbhX59K = (String) pair.getSecond();
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "AvatarColor(pair=" + this.eszJ2B0a + ")";
    }
}
