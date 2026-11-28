package p158f4;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final boolean q1ORKN;
    public final String qLLw0g;
    public final String rjljd6i;
    public final boolean zDWsfFRp;
    public final String zPJpxWz;

    public AAnYcst(String bankName, String str, String str2, boolean z10, boolean z11, String str3, String str4, String str5, String str6, String str7, String str8, boolean z12) {
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        this.eszJ2B0a = bankName;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = z10;
        this.ivfTYNl = z11;
        this.osx7Pl0E = str3;
        this.dUI84 = str4;
        this.oZ7qYn = str5;
        this.rjljd6i = str6;
        this.zPJpxWz = str7;
        this.qLLw0g = str8;
        this.q1ORKN = z12;
    }

    public static /* synthetic */ AAnYcst aXYSYCVY(AAnYcst aAnYcst, String str, String str2, String str3, boolean z10, boolean z11, String str4, String str5, String str6, String str7, String str8, String str9, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aAnYcst.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            str2 = aAnYcst.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            str3 = aAnYcst.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            z10 = aAnYcst.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            z11 = aAnYcst.ivfTYNl;
        }
        if ((i10 & 32) != 0) {
            str4 = aAnYcst.osx7Pl0E;
        }
        if ((i10 & 64) != 0) {
            str5 = aAnYcst.dUI84;
        }
        if ((i10 & 128) != 0) {
            str6 = aAnYcst.oZ7qYn;
        }
        if ((i10 & 256) != 0) {
            str7 = aAnYcst.rjljd6i;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str8 = aAnYcst.zPJpxWz;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str9 = aAnYcst.qLLw0g;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            z12 = aAnYcst.q1ORKN;
        }
        String str10 = str9;
        boolean z13 = z12;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        boolean z14 = z11;
        String str15 = str4;
        return aAnYcst.eszJ2B0a(str, str2, str3, z10, z14, str15, str13, str14, str11, str12, str10, z13);
    }

    public final String dUI84() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && this.zDWsfFRp == aAnYcst.zDWsfFRp && this.ivfTYNl == aAnYcst.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84) && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, aAnYcst.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, aAnYcst.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, aAnYcst.qLLw0g) && this.q1ORKN == aAnYcst.q1ORKN;
    }

    public final AAnYcst eszJ2B0a(String bankName, String str, String str2, boolean z10, boolean z11, String str3, String str4, String str5, String str6, String str7, String str8, boolean z12) {
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        return new AAnYcst(bankName, str, str2, z10, z11, str3, str4, str5, str6, str7, str8, z12);
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31;
        String str3 = this.osx7Pl0E;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dUI84;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.oZ7qYn;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.rjljd6i;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.zPJpxWz;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.qLLw0g;
        return ((iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31) + Boolean.hashCode(this.q1ORKN);
    }

    public final String ivfTYNl() {
        return this.oZ7qYn;
    }

    public final String oZ7qYn() {
        return this.zPJpxWz;
    }

    public final String osx7Pl0E() {
        return this.qLLw0g;
    }

    public final boolean qLLw0g() {
        return this.q1ORKN;
    }

    public final boolean rjljd6i() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "LinkedInstrumentUIData(bankName=" + this.eszJ2B0a + ", accRefId=" + this.aXYSYCVY + ", logoUrl=" + this.eLbhX59K + ", isMPinSet=" + this.zDWsfFRp + ", isLoading=" + this.ivfTYNl + ", accountType=" + this.osx7Pl0E + ", branchAddress=" + this.dUI84 + ", customerName=" + this.oZ7qYn + ", ifsc=" + this.rjljd6i + ", vpa=" + this.zPJpxWz + ", formattedAmount=" + this.qLLw0g + ", isReceivingAmountDisabled=" + this.q1ORKN + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public final boolean zPJpxWz() {
        return this.zDWsfFRp;
    }
}
