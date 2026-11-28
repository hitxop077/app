package p525r5;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final RFQ3AA8 eszJ2B0a;
    public final String ivfTYNl;
    public final String zDWsfFRp;

    public AAnYcst(RFQ3AA8 loggableEventType, String verticalName, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(loggableEventType, "loggableEventType");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        this.eszJ2B0a = loggableEventType;
        this.aXYSYCVY = verticalName;
        this.eLbhX59K = str;
        this.zDWsfFRp = str2;
        this.ivfTYNl = str3;
    }

    public final String aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final String eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ivfTYNl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "LoggableEvent(loggableEventType=" + this.eszJ2B0a + ", verticalName=" + this.aXYSYCVY + ", customMessage=" + this.eLbhX59K + ", errorMessage=" + this.zDWsfFRp + ", customMessage1=" + this.ivfTYNl + ")";
    }

    public final RFQ3AA8 zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ AAnYcst(RFQ3AA8 rfq3aa8, String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(rfq3aa8, str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4);
    }
}
