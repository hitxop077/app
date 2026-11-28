package p643v2;

import Jk.lHPv.dmEsJK;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final boolean qLLw0g;
    public final boolean rjljd6i;
    public final String zDWsfFRp;
    public final RFQ3AA8 zPJpxWz;

    public AAnYcst(String source, String payClickId, String str, String str2, String str3, String str4, String splitDescription, String str5, boolean z10, RFQ3AA8 extraInfo, boolean z11) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(payClickId, "payClickId");
        Intrinsics.checkNotNullParameter(splitDescription, "splitDescription");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.eszJ2B0a = source;
        this.aXYSYCVY = payClickId;
        this.eLbhX59K = str;
        this.zDWsfFRp = str2;
        this.ivfTYNl = str3;
        this.osx7Pl0E = str4;
        this.dUI84 = splitDescription;
        this.oZ7qYn = str5;
        this.rjljd6i = z10;
        this.zPJpxWz = extraInfo;
        this.qLLw0g = z11;
    }

    public final RFQ3AA8 aXYSYCVY() {
        return this.zPJpxWz;
    }

    public final String dUI84() {
        return this.dUI84;
    }

    public final String eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84) && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn) && this.rjljd6i == aAnYcst.rjljd6i && Intrinsics.areEqual(this.zPJpxWz, aAnYcst.zPJpxWz) && this.qLLw0g == aAnYcst.qLLw0g;
    }

    public final String eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ivfTYNl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.osx7Pl0E;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.dUI84.hashCode()) * 31;
        String str5 = this.oZ7qYn;
        return ((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.rjljd6i)) * 31) + this.zPJpxWz.hashCode()) * 31) + Boolean.hashCode(this.qLLw0g);
    }

    public final String ivfTYNl() {
        return this.eLbhX59K;
    }

    public final String oZ7qYn() {
        return this.osx7Pl0E;
    }

    public final String osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final boolean qLLw0g() {
        return this.rjljd6i;
    }

    public final String rjljd6i() {
        return this.oZ7qYn;
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public final boolean zPJpxWz() {
        return this.qLLw0g;
    }

    public String toString() {
        return "MPCPayDetails(source=" + this.eszJ2B0a + ", payClickId=" + this.aXYSYCVY + ", payeeId=" + this.eLbhX59K + ", amount=" + this.zDWsfFRp + ", note=" + this.ivfTYNl + ", splitId=" + this.osx7Pl0E + dmEsJK.jyuyeTsPYp + this.dUI84 + ", textOnCtaForPulse=" + this.oZ7qYn + ", isRepeatPayment=" + this.rjljd6i + ", extraInfo=" + this.zPJpxWz + ", isCommentEditable=" + this.qLLw0g + ")";
    }

    public /* synthetic */ AAnYcst(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z10, RFQ3AA8 rfq3aa8, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? "" : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? false : z10, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new RFQ3AA8(false, false, 3, null) : rfq3aa8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? true : z11);
    }
}
