package tmwql;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public final Object aXYSYCVY;
    public final boolean dUI84;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final String osx7Pl0E;
    public final boolean zDWsfFRp;

    public XbU7b(String str, Object obj, boolean z10, boolean z11, boolean z12, String str2, boolean z13) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = obj;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
        this.ivfTYNl = z12;
        this.osx7Pl0E = str2;
        this.dUI84 = z13;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && this.eLbhX59K == xbU7b.eLbhX59K && this.zDWsfFRp == xbU7b.zDWsfFRp && this.ivfTYNl == xbU7b.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, xbU7b.osx7Pl0E) && this.dUI84 == xbU7b.dUI84;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Object obj = this.aXYSYCVY;
        int iHashCode2 = (((((((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31;
        String str = this.osx7Pl0E;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.dUI84);
    }

    public String toString() {
        return "ParameterInformation(name=" + this.eszJ2B0a + ", value=" + this.aXYSYCVY + ", fromDefault=" + this.eLbhX59K + ", static=" + this.zDWsfFRp + ", compared=" + this.ivfTYNl + ", inlineClass=" + this.osx7Pl0E + ", stable=" + this.dUI84 + ')';
    }
}
