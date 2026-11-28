package Ef;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Bv3FS {
    public final String aXYSYCVY;
    public final String bsO5Vo;
    public String c1pvtY;
    public final Integer dUI84;
    public String eImdmIyv;
    public String eLbhX59K;
    public final String eTQUrp;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final Integer jAM6dcNA;
    public final boolean mK94T;
    public final boolean mTWLV;
    public final String n84TFkA9;
    public String oZ7qYn;
    public final String osx7Pl0E;
    public final boolean oyaOvpOs;
    public final Ae.AAnYcst.MY3jR q1ORKN;
    public final String qLLw0g;
    public final boolean rJCQt16;
    public final String rjljd6i;
    public boolean rtsRj;
    public String sMxPLer;
    public final String uTIfLNK0;
    public final String uYRSwDm;
    public final String yxejkub;
    public final int zDWsfFRp;
    public final String zPJpxWz;

    public Bv3FS(String str, String str2, String amount, int i10, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, Ae.AAnYcst.MY3jR mY3jR, String str9, String str10, String str11, boolean z10, boolean z11, Integer num2, boolean z12, boolean z13, String str12, String str13, String str14, String str15, String str16, boolean z14, String str17) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = amount;
        this.zDWsfFRp = i10;
        this.ivfTYNl = str3;
        this.osx7Pl0E = str4;
        this.dUI84 = num;
        this.oZ7qYn = str5;
        this.rjljd6i = str6;
        this.zPJpxWz = str7;
        this.qLLw0g = str8;
        this.q1ORKN = mY3jR;
        this.uTIfLNK0 = str9;
        this.uYRSwDm = str10;
        this.yxejkub = str11;
        this.mTWLV = z10;
        this.rJCQt16 = z11;
        this.jAM6dcNA = num2;
        this.rtsRj = z12;
        this.oyaOvpOs = z13;
        this.n84TFkA9 = str12;
        this.bsO5Vo = str13;
        this.sMxPLer = str14;
        this.c1pvtY = str15;
        this.eImdmIyv = str16;
        this.mK94T = z14;
        this.eTQUrp = str17;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean dUI84() {
        return this.rtsRj;
    }

    public final String eLbhX59K() {
        return this.rjljd6i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bv3FS)) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, bv3FS.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, bv3FS.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, bv3FS.eLbhX59K) && this.zDWsfFRp == bv3FS.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, bv3FS.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, bv3FS.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, bv3FS.dUI84) && Intrinsics.areEqual(this.oZ7qYn, bv3FS.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, bv3FS.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, bv3FS.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, bv3FS.qLLw0g) && this.q1ORKN == bv3FS.q1ORKN && Intrinsics.areEqual(this.uTIfLNK0, bv3FS.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, bv3FS.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, bv3FS.yxejkub) && this.mTWLV == bv3FS.mTWLV && this.rJCQt16 == bv3FS.rJCQt16 && Intrinsics.areEqual(this.jAM6dcNA, bv3FS.jAM6dcNA) && this.rtsRj == bv3FS.rtsRj && this.oyaOvpOs == bv3FS.oyaOvpOs && Intrinsics.areEqual(this.n84TFkA9, bv3FS.n84TFkA9) && Intrinsics.areEqual(this.bsO5Vo, bv3FS.bsO5Vo) && Intrinsics.areEqual(this.sMxPLer, bv3FS.sMxPLer) && Intrinsics.areEqual(this.c1pvtY, bv3FS.c1pvtY) && Intrinsics.areEqual(this.eImdmIyv, bv3FS.eImdmIyv) && this.mK94T == bv3FS.mK94T && Intrinsics.areEqual(this.eTQUrp, bv3FS.eTQUrp);
    }

    public final Ae.AAnYcst.MY3jR eszJ2B0a() {
        return this.q1ORKN;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.eLbhX59K.hashCode()) * 31) + Integer.hashCode(this.zDWsfFRp)) * 31;
        String str3 = this.ivfTYNl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.osx7Pl0E;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.dUI84;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.oZ7qYn;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.rjljd6i;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.zPJpxWz;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.qLLw0g;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Ae.AAnYcst.MY3jR mY3jR = this.q1ORKN;
        int iHashCode10 = (iHashCode9 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        String str9 = this.uTIfLNK0;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.uYRSwDm;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.yxejkub;
        int iHashCode13 = (((((iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + Boolean.hashCode(this.rJCQt16)) * 31;
        Integer num2 = this.jAM6dcNA;
        int iHashCode14 = (((((iHashCode13 + (num2 == null ? 0 : num2.hashCode())) * 31) + Boolean.hashCode(this.rtsRj)) * 31) + Boolean.hashCode(this.oyaOvpOs)) * 31;
        String str12 = this.n84TFkA9;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.bsO5Vo;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.sMxPLer;
        int iHashCode17 = (iHashCode16 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.c1pvtY;
        int iHashCode18 = (iHashCode17 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.eImdmIyv;
        int iHashCode19 = (((iHashCode18 + (str16 == null ? 0 : str16.hashCode())) * 31) + Boolean.hashCode(this.mK94T)) * 31;
        String str17 = this.eTQUrp;
        return iHashCode19 + (str17 != null ? str17.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.sMxPLer;
    }

    public final boolean oZ7qYn() {
        return this.rJCQt16;
    }

    public final boolean osx7Pl0E() {
        return this.mTWLV;
    }

    public final void rjljd6i(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eLbhX59K = str;
    }

    public String toString() {
        return "PostPaymentPrimaryCardStaticData(payeeName=" + this.eszJ2B0a + ", payerName=" + this.aXYSYCVY + ", amount=" + this.eLbhX59K + ", pollingTime=" + this.zDWsfFRp + ", payeeTxnMsg=" + this.ivfTYNl + ", payeeProfileUrl=" + this.osx7Pl0E + ", payeeProfileResId=" + this.dUI84 + ", ifscCode=" + this.oZ7qYn + ", comment=" + this.rjljd6i + ", payeeAccountNoOrVpa=" + this.zPJpxWz + ", payeeBankName=" + this.qLLw0g + ", accountNumberOrVpaSelected=" + this.q1ORKN + ", selectedBankIfsc=" + this.uTIfLNK0 + ", destinationMessage=" + this.uYRSwDm + ", receiverIfsc=" + this.yxejkub + ", isCollectRequest=" + this.mTWLV + ", isScanPayFlow=" + this.rJCQt16 + ", bgColor=" + this.jAM6dcNA + ", isPredefinedTxnIdFlow=" + this.rtsRj + ", isPGP2MFlow=" + this.oyaOvpOs + ", merchantDisplayName=" + this.n84TFkA9 + ", payerMaskedAccountNumber=" + this.bsO5Vo + ", foreignCurrency=" + this.sMxPLer + ", foreignAmount=" + this.c1pvtY + ", inrIntlTxt=" + this.eImdmIyv + ", isUpiLiteTopUptFlow=" + this.mK94T + ", logoUrl=" + this.eTQUrp + ")";
    }

    public final String zDWsfFRp() {
        return this.uYRSwDm;
    }
}
