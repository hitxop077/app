package p713xf;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public final List aXYSYCVY;
    public final String eszJ2B0a;

    public LNd998w(String text, List list) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.eszJ2B0a = text;
        this.aXYSYCVY = list;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY);
    }

    public final List eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        List list = this.aXYSYCVY;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "HeaderInfo(text=" + this.eszJ2B0a + ", resource=" + this.aXYSYCVY + ")";
    }
}
