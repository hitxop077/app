package p199gf;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.transaction.BottomSheetData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b {
    public static final int yxejkub = BottomSheetData.$stable;
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final int eszJ2B0a;
    public final String ivfTYNl;
    public final boolean oZ7qYn;
    public final BottomSheetData osx7Pl0E;
    public final boolean q1ORKN;
    public final Pair qLLw0g;
    public final boolean rjljd6i;
    public final String uTIfLNK0;
    public final boolean uYRSwDm;
    public final boolean zDWsfFRp;
    public final String zPJpxWz;

    public XbU7b(int i10, String str, String str2, boolean z10, String str3, BottomSheetData bottomSheetData, String str4, boolean z11, boolean z12, String str5, Pair pair, boolean z13, String str6, boolean z14) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = z10;
        this.ivfTYNl = str3;
        this.osx7Pl0E = bottomSheetData;
        this.dUI84 = str4;
        this.oZ7qYn = z11;
        this.rjljd6i = z12;
        this.zPJpxWz = str5;
        this.qLLw0g = pair;
        this.q1ORKN = z13;
        this.uTIfLNK0 = str6;
        this.uYRSwDm = z14;
    }

    public final BottomSheetData aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public final String dUI84() {
        return this.eLbhX59K;
    }

    public final Pair eLbhX59K() {
        return this.qLLw0g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return this.eszJ2B0a == xbU7b.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K) && this.zDWsfFRp == xbU7b.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, xbU7b.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, xbU7b.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, xbU7b.dUI84) && this.oZ7qYn == xbU7b.oZ7qYn && this.rjljd6i == xbU7b.rjljd6i && Intrinsics.areEqual(this.zPJpxWz, xbU7b.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, xbU7b.qLLw0g) && this.q1ORKN == xbU7b.q1ORKN && Intrinsics.areEqual(this.uTIfLNK0, xbU7b.uTIfLNK0) && this.uYRSwDm == xbU7b.uYRSwDm;
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31;
        String str3 = this.ivfTYNl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        BottomSheetData bottomSheetData = this.osx7Pl0E;
        int iHashCode5 = (iHashCode4 + (bottomSheetData == null ? 0 : bottomSheetData.hashCode())) * 31;
        String str4 = this.dUI84;
        int iHashCode6 = (((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + Boolean.hashCode(this.rjljd6i)) * 31;
        String str5 = this.zPJpxWz;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Pair pair = this.qLLw0g;
        int iHashCode8 = (((iHashCode7 + (pair == null ? 0 : pair.hashCode())) * 31) + Boolean.hashCode(this.q1ORKN)) * 31;
        String str6 = this.uTIfLNK0;
        return ((iHashCode8 + (str6 != null ? str6.hashCode() : 0)) * 31) + Boolean.hashCode(this.uYRSwDm);
    }

    public final String ivfTYNl() {
        return this.ivfTYNl;
    }

    public final String oZ7qYn() {
        return this.dUI84;
    }

    public final String osx7Pl0E() {
        return this.zPJpxWz;
    }

    public final boolean q1ORKN() {
        return this.uYRSwDm;
    }

    public final boolean qLLw0g() {
        return this.zDWsfFRp;
    }

    public final int rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "ErrorResolutionParams(statusCode=" + this.eszJ2B0a + ", errorCode=" + this.aXYSYCVY + ", responseCode=" + this.eLbhX59K + ", isIntermediateScreenEnabled=" + this.zDWsfFRp + ", receiverUserState=" + this.ivfTYNl + ", preSelectionBottomSheet=" + this.osx7Pl0E + ", senderInstrumentState=" + this.dUI84 + ", isGlobalScan=" + this.oZ7qYn + ", isTimeout=" + this.rjljd6i + ", receiverVPA=" + this.zPJpxWz + ", receiverBankDetails=" + this.qLLw0g + ", isSelfTransfer=" + this.q1ORKN + ", receiverMid=" + this.uTIfLNK0 + ", isReplayIntent=" + this.uYRSwDm + ")";
    }

    public final boolean uTIfLNK0() {
        return this.q1ORKN;
    }

    public final boolean uYRSwDm() {
        return this.rjljd6i;
    }

    public final String zDWsfFRp() {
        return this.uTIfLNK0;
    }

    public final boolean zPJpxWz() {
        return this.oZ7qYn;
    }
}
