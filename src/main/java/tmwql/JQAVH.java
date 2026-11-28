package tmwql;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int ivfTYNl;
    public final String zDWsfFRp;

    public JQAVH(int i10, int i11, int i12, String str, int i13) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = str;
        this.ivfTYNl = i13;
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        return this.eszJ2B0a == jqavh.eszJ2B0a && this.aXYSYCVY == jqavh.aXYSYCVY && this.eLbhX59K == jqavh.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, jqavh.zDWsfFRp) && this.ivfTYNl == jqavh.ivfTYNl;
    }

    public final int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31;
        String str = this.zDWsfFRp;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.ivfTYNl);
    }

    public String toString() {
        return "SourceLocation(lineNumber=" + this.eszJ2B0a + ", offset=" + this.aXYSYCVY + ", length=" + this.eLbhX59K + ", sourceFile=" + this.zDWsfFRp + ", packageHash=" + this.ivfTYNl + ')';
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
