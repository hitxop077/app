package p291jf;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;

    public LNd998w(String label, String str, String amount) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.eszJ2B0a = label;
        this.aXYSYCVY = str;
        this.eLbhX59K = amount;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "FeeDisplayItem(label=" + this.eszJ2B0a + ", subtitle=" + this.aXYSYCVY + ", amount=" + this.eLbhX59K + ")";
    }
}
