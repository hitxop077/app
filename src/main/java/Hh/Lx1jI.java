package Hh;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Lx1jI {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final Function0 zDWsfFRp;

    public Lx1jI(String id2, int i10, int i11, Function0 deeplink) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.eszJ2B0a = id2;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = deeplink;
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lx1jI.eszJ2B0a) && this.aXYSYCVY == lx1jI.aXYSYCVY && this.eLbhX59K == lx1jI.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, lx1jI.zDWsfFRp);
    }

    public final Function0 eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "SearchPageOption(id=" + this.eszJ2B0a + ", labelRes=" + this.aXYSYCVY + ", iconRes=" + this.eLbhX59K + ", deeplink=" + this.zDWsfFRp + ")";
    }

    public final int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
