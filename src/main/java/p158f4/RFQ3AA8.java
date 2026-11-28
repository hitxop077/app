package p158f4;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public final String aXYSYCVY;
    public final List eLbhX59K;
    public final boolean eszJ2B0a;
    public final String zDWsfFRp;

    public RFQ3AA8(boolean z10, String title, List customTypes, String pulseLabel) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(customTypes, "customTypes");
        Intrinsics.checkNotNullParameter(pulseLabel, "pulseLabel");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = title;
        this.eLbhX59K = customTypes;
        this.zDWsfFRp = pulseLabel;
    }

    public static /* synthetic */ RFQ3AA8 aXYSYCVY(RFQ3AA8 rfq3aa8, boolean z10, String str, List list, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = rfq3aa8.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            str = rfq3aa8.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            list = rfq3aa8.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            str2 = rfq3aa8.zDWsfFRp;
        }
        return rfq3aa8.eszJ2B0a(z10, str, list, str2);
    }

    public final List eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return this.eszJ2B0a == rfq3aa8.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp);
    }

    public final RFQ3AA8 eszJ2B0a(boolean z10, String title, List customTypes, String pulseLabel) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(customTypes, "customTypes");
        Intrinsics.checkNotNullParameter(pulseLabel, "pulseLabel");
        return new RFQ3AA8(z10, title, customTypes, pulseLabel);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final boolean osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "TabFilter(isSelected=" + this.eszJ2B0a + ", title=" + this.aXYSYCVY + ", customTypes=" + this.eLbhX59K + ", pulseLabel=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
