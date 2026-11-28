package Mg;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final Pair eszJ2B0a;

    public LNd998w(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        this.eszJ2B0a = pair;
        this.aXYSYCVY = ((Number) pair.getFirst()).intValue();
        this.eLbhX59K = ((Number) pair.getSecond()).intValue();
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "NameInitialsColor(pair=" + this.eszJ2B0a + ")";
    }
}
