package p713xf;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class W7Cnq5 {
    public static final int osx7Pl0E = 8;
    public final LNd998w aXYSYCVY;
    public final LNd998w eLbhX59K;
    public final LNd998w eszJ2B0a;
    public final List ivfTYNl;
    public final String zDWsfFRp;

    public W7Cnq5(LNd998w header1, LNd998w lNd998w, LNd998w lNd998w2, String initials, List receiverImageList) {
        Intrinsics.checkNotNullParameter(header1, "header1");
        Intrinsics.checkNotNullParameter(initials, "initials");
        Intrinsics.checkNotNullParameter(receiverImageList, "receiverImageList");
        this.eszJ2B0a = header1;
        this.aXYSYCVY = lNd998w;
        this.eLbhX59K = lNd998w2;
        this.zDWsfFRp = initials;
        this.ivfTYNl = receiverImageList;
    }

    public final LNd998w aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final LNd998w eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, w7Cnq5.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, w7Cnq5.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, w7Cnq5.ivfTYNl);
    }

    public final LNd998w eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        LNd998w lNd998w = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (lNd998w == null ? 0 : lNd998w.hashCode())) * 31;
        LNd998w lNd998w2 = this.eLbhX59K;
        return ((((iHashCode2 + (lNd998w2 != null ? lNd998w2.hashCode() : 0)) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
    }

    public final List ivfTYNl() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "ProfileModelKMM(header1=" + this.eszJ2B0a + ", header2=" + this.aXYSYCVY + ", header3=" + this.eLbhX59K + ", initials=" + this.zDWsfFRp + ", receiverImageList=" + this.ivfTYNl + ")";
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
