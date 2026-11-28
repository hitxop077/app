package p291jf;

import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Gyx10a {
    public static final int qLLw0g = 8;
    public final String aXYSYCVY;
    public final NUIvmoc dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final boolean oZ7qYn;
    public final List osx7Pl0E;
    public final boolean rjljd6i;
    public final String zDWsfFRp;
    public final String zPJpxWz;

    public Gyx10a(String displayName, String str, String str2, String str3, String str4, List list, NUIvmoc style, boolean z10, boolean z11, String str5) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(style, "style");
        this.eszJ2B0a = displayName;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = str4;
        this.osx7Pl0E = list;
        this.dUI84 = style;
        this.oZ7qYn = z10;
        this.rjljd6i = z11;
        this.zPJpxWz = str5;
    }

    public static /* synthetic */ Gyx10a aXYSYCVY(Gyx10a gyx10a, String str, String str2, String str3, String str4, String str5, List list, NUIvmoc nUIvmoc, boolean z10, boolean z11, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gyx10a.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            str2 = gyx10a.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            str3 = gyx10a.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            str4 = gyx10a.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            str5 = gyx10a.ivfTYNl;
        }
        if ((i10 & 32) != 0) {
            list = gyx10a.osx7Pl0E;
        }
        if ((i10 & 64) != 0) {
            nUIvmoc = gyx10a.dUI84;
        }
        if ((i10 & 128) != 0) {
            z10 = gyx10a.oZ7qYn;
        }
        if ((i10 & 256) != 0) {
            z11 = gyx10a.rjljd6i;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str6 = gyx10a.zPJpxWz;
        }
        boolean z12 = z11;
        String str7 = str6;
        NUIvmoc nUIvmoc2 = nUIvmoc;
        boolean z13 = z10;
        String str8 = str5;
        List list2 = list;
        return gyx10a.eszJ2B0a(str, str2, str3, str4, str8, list2, nUIvmoc2, z13, z12, str7);
    }

    public final String dUI84() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Gyx10a)) {
            return false;
        }
        Gyx10a gyx10a = (Gyx10a) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, gyx10a.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gyx10a.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gyx10a.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, gyx10a.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, gyx10a.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, gyx10a.osx7Pl0E) && this.dUI84 == gyx10a.dUI84 && this.oZ7qYn == gyx10a.oZ7qYn && this.rjljd6i == gyx10a.rjljd6i && Intrinsics.areEqual(this.zPJpxWz, gyx10a.zPJpxWz);
    }

    public final Gyx10a eszJ2B0a(String displayName, String str, String str2, String str3, String str4, List list, NUIvmoc style, boolean z10, boolean z11, String str5) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(style, "style");
        return new Gyx10a(displayName, str, str2, str3, str4, list, style, z10, z11, str5);
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List list = this.osx7Pl0E;
        int iHashCode6 = (((((((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + this.dUI84.hashCode()) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + Boolean.hashCode(this.rjljd6i)) * 31;
        String str5 = this.zPJpxWz;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.ivfTYNl;
    }

    public final List oZ7qYn() {
        return this.osx7Pl0E;
    }

    public final String osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final boolean qLLw0g() {
        return this.rjljd6i;
    }

    public final NUIvmoc rjljd6i() {
        return this.dUI84;
    }

    public String toString() {
        return "ProfileModel(displayName=" + this.eszJ2B0a + ", subHeader=" + this.aXYSYCVY + ", paymentAddress=" + this.eLbhX59K + ", paymentAddressURL=" + this.zDWsfFRp + ", initials=" + this.ivfTYNl + ", profileImagesList=" + this.osx7Pl0E + ", style=" + this.dUI84 + ", verifiedTick=" + this.oZ7qYn + ", isP2MFlow=" + this.rjljd6i + ", fallBackPaymentAddressURL=" + this.zPJpxWz + ")";
    }

    public final String zDWsfFRp() {
        return this.zPJpxWz;
    }

    public final String zPJpxWz() {
        return this.aXYSYCVY;
    }
}
