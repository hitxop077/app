package com.paytm.android.chat.usecase.onboarding;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public final String aXYSYCVY;
    public final String bsO5Vo;
    public final boolean c1pvtY;
    public final String dUI84;
    public final String eImdmIyv;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final boolean jAM6dcNA;
    public final String mK94T;
    public final boolean mTWLV;
    public final String n84TFkA9;
    public final boolean oZ7qYn;
    public final String osx7Pl0E;
    public final String oyaOvpOs;
    public final String q1ORKN;
    public final boolean qLLw0g;
    public final boolean rJCQt16;
    public final boolean rjljd6i;
    public final String rtsRj;
    public final String sMxPLer;
    public final String uTIfLNK0;
    public final String uYRSwDm;
    public final boolean yxejkub;
    public final String zDWsfFRp;
    public final boolean zPJpxWz;

    public RFQ3AA8(String title, String str, String str2, String str3, String str4, String avatarName, String str5, boolean z10, boolean z11, boolean z12, boolean z13, String str6, String str7, String str8, boolean z14, boolean z15, boolean z16, boolean z17, String str9, String str10, String str11, String str12, String str13, boolean z18, String str14, String str15) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(avatarName, "avatarName");
        this.eszJ2B0a = title;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = str4;
        this.osx7Pl0E = avatarName;
        this.dUI84 = str5;
        this.oZ7qYn = z10;
        this.rjljd6i = z11;
        this.zPJpxWz = z12;
        this.qLLw0g = z13;
        this.q1ORKN = str6;
        this.uTIfLNK0 = str7;
        this.uYRSwDm = str8;
        this.yxejkub = z14;
        this.mTWLV = z15;
        this.rJCQt16 = z16;
        this.jAM6dcNA = z17;
        this.rtsRj = str9;
        this.oyaOvpOs = str10;
        this.n84TFkA9 = str11;
        this.bsO5Vo = str12;
        this.sMxPLer = str13;
        this.c1pvtY = z18;
        this.eImdmIyv = str14;
        this.mK94T = str15;
    }

    public static /* synthetic */ RFQ3AA8 aXYSYCVY(RFQ3AA8 rfq3aa8, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, boolean z12, boolean z13, String str8, String str9, String str10, boolean z14, boolean z15, boolean z16, boolean z17, String str11, String str12, String str13, String str14, String str15, boolean z18, String str16, String str17, int i10, Object obj) {
        String str18;
        String str19;
        String str20 = (i10 & 1) != 0 ? rfq3aa8.eszJ2B0a : str;
        String str21 = (i10 & 2) != 0 ? rfq3aa8.aXYSYCVY : str2;
        String str22 = (i10 & 4) != 0 ? rfq3aa8.eLbhX59K : str3;
        String str23 = (i10 & 8) != 0 ? rfq3aa8.zDWsfFRp : str4;
        String str24 = (i10 & 16) != 0 ? rfq3aa8.ivfTYNl : str5;
        String str25 = (i10 & 32) != 0 ? rfq3aa8.osx7Pl0E : str6;
        String str26 = (i10 & 64) != 0 ? rfq3aa8.dUI84 : str7;
        boolean z19 = (i10 & 128) != 0 ? rfq3aa8.oZ7qYn : z10;
        boolean z20 = (i10 & 256) != 0 ? rfq3aa8.rjljd6i : z11;
        boolean z21 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? rfq3aa8.zPJpxWz : z12;
        boolean z22 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? rfq3aa8.qLLw0g : z13;
        String str27 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? rfq3aa8.q1ORKN : str8;
        String str28 = (i10 & 4096) != 0 ? rfq3aa8.uTIfLNK0 : str9;
        String str29 = (i10 & 8192) != 0 ? rfq3aa8.uYRSwDm : str10;
        String str30 = str20;
        boolean z23 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? rfq3aa8.yxejkub : z14;
        boolean z24 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? rfq3aa8.mTWLV : z15;
        boolean z25 = (i10 & 65536) != 0 ? rfq3aa8.rJCQt16 : z16;
        boolean z26 = (i10 & 131072) != 0 ? rfq3aa8.jAM6dcNA : z17;
        String str31 = (i10 & 262144) != 0 ? rfq3aa8.rtsRj : str11;
        String str32 = (i10 & 524288) != 0 ? rfq3aa8.oyaOvpOs : str12;
        String str33 = (i10 & 1048576) != 0 ? rfq3aa8.n84TFkA9 : str13;
        String str34 = (i10 & 2097152) != 0 ? rfq3aa8.bsO5Vo : str14;
        String str35 = (i10 & 4194304) != 0 ? rfq3aa8.sMxPLer : str15;
        boolean z27 = (i10 & 8388608) != 0 ? rfq3aa8.c1pvtY : z18;
        String str36 = (i10 & 16777216) != 0 ? rfq3aa8.eImdmIyv : str16;
        if ((i10 & 33554432) != 0) {
            str19 = str36;
            str18 = rfq3aa8.mK94T;
        } else {
            str18 = str17;
            str19 = str36;
        }
        return rfq3aa8.eszJ2B0a(str30, str21, str22, str23, str24, str25, str26, z19, z20, z21, z22, str27, str28, str29, z23, z24, z25, z26, str31, str32, str33, str34, str35, z27, str19, str18);
    }

    public final String bsO5Vo() {
        return this.aXYSYCVY;
    }

    public final String c1pvtY() {
        return this.eszJ2B0a;
    }

    public final String dUI84() {
        return this.sMxPLer;
    }

    public final String eImdmIyv() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.osx7Pl0E;
    }

    public final boolean eTQUrp() {
        return this.c1pvtY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, rfq3aa8.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, rfq3aa8.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, rfq3aa8.dUI84) && this.oZ7qYn == rfq3aa8.oZ7qYn && this.rjljd6i == rfq3aa8.rjljd6i && this.zPJpxWz == rfq3aa8.zPJpxWz && this.qLLw0g == rfq3aa8.qLLw0g && Intrinsics.areEqual(this.q1ORKN, rfq3aa8.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, rfq3aa8.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, rfq3aa8.uYRSwDm) && this.yxejkub == rfq3aa8.yxejkub && this.mTWLV == rfq3aa8.mTWLV && this.rJCQt16 == rfq3aa8.rJCQt16 && this.jAM6dcNA == rfq3aa8.jAM6dcNA && Intrinsics.areEqual(this.rtsRj, rfq3aa8.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, rfq3aa8.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, rfq3aa8.n84TFkA9) && Intrinsics.areEqual(this.bsO5Vo, rfq3aa8.bsO5Vo) && Intrinsics.areEqual(this.sMxPLer, rfq3aa8.sMxPLer) && this.c1pvtY == rfq3aa8.c1pvtY && Intrinsics.areEqual(this.eImdmIyv, rfq3aa8.eImdmIyv) && Intrinsics.areEqual(this.mK94T, rfq3aa8.mK94T);
    }

    public final RFQ3AA8 eszJ2B0a(String title, String str, String str2, String str3, String str4, String avatarName, String str5, boolean z10, boolean z11, boolean z12, boolean z13, String str6, String str7, String str8, boolean z14, boolean z15, boolean z16, boolean z17, String str9, String str10, String str11, String str12, String str13, boolean z18, String str14, String str15) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(avatarName, "avatarName");
        return new RFQ3AA8(title, str, str2, str3, str4, avatarName, str5, z10, z11, z12, z13, str6, str7, str8, z14, z15, z16, z17, str9, str10, str11, str12, str13, z18, str14, str15);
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
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.osx7Pl0E.hashCode()) * 31;
        String str5 = this.dUI84;
        int iHashCode6 = (((((((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + Boolean.hashCode(this.rjljd6i)) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31) + Boolean.hashCode(this.qLLw0g)) * 31;
        String str6 = this.q1ORKN;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.uTIfLNK0;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.uYRSwDm;
        int iHashCode9 = (((((((((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + Boolean.hashCode(this.yxejkub)) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + Boolean.hashCode(this.rJCQt16)) * 31) + Boolean.hashCode(this.jAM6dcNA)) * 31;
        String str9 = this.rtsRj;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.oyaOvpOs;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.n84TFkA9;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.bsO5Vo;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.sMxPLer;
        int iHashCode14 = (((iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31) + Boolean.hashCode(this.c1pvtY)) * 31;
        String str14 = this.eImdmIyv;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.mK94T;
        return iHashCode15 + (str15 != null ? str15.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.uYRSwDm;
    }

    public final boolean jAM6dcNA() {
        return this.mTWLV;
    }

    public final String mK94T() {
        return this.eImdmIyv;
    }

    public final boolean mTWLV() {
        return this.zPJpxWz;
    }

    public final boolean n84TFkA9() {
        return this.qLLw0g;
    }

    public final boolean nyeBEo() {
        return this.rJCQt16;
    }

    public final String oZ7qYn() {
        return this.bsO5Vo;
    }

    public final String osx7Pl0E() {
        return this.n84TFkA9;
    }

    public final boolean oyaOvpOs() {
        return this.rjljd6i;
    }

    public final String q1ORKN() {
        return this.dUI84;
    }

    public final String qLLw0g() {
        return this.q1ORKN;
    }

    public final boolean rJCQt16() {
        return this.yxejkub;
    }

    public final String rjljd6i() {
        return this.ivfTYNl;
    }

    public final boolean rtsRj() {
        return this.oZ7qYn;
    }

    public final String sMxPLer() {
        return this.uTIfLNK0;
    }

    public final String uTIfLNK0() {
        return this.oyaOvpOs;
    }

    public final String uYRSwDm() {
        return this.rtsRj;
    }

    public final boolean yxejkub() {
        return this.jAM6dcNA;
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public final String zPJpxWz() {
        return this.mK94T;
    }

    public String toString() {
        return "OnBoardingItem(title=" + this.eszJ2B0a + ", subtitle=" + this.aXYSYCVY + ", verifiedName=" + this.eLbhX59K + ", businessName=" + this.zDWsfFRp + ", linkedBank=" + this.ivfTYNl + HKdYpEQOaC.hlkMhAat + this.osx7Pl0E + ", profileUrl=" + this.dUI84 + ", showPayButton=" + this.oZ7qYn + ", showScanButton=" + this.rjljd6i + ", showDismissIcon=" + this.zPJpxWz + ", showVerifiedTickOnTitle=" + this.qLLw0g + ", paytmSince=" + this.q1ORKN + ", tipDescription=" + this.uTIfLNK0 + ", businessTag=" + this.uYRSwDm + ", showInviteIcon=" + this.yxejkub + ", showInviteView=" + this.mTWLV + ", isWalletUser=" + this.rJCQt16 + ", shouldHideBottomBar=" + this.jAM6dcNA + ", referralTitleText=" + this.rtsRj + ", referralSubTitleText=" + this.oyaOvpOs + ", inviteDormantButtonText=" + this.n84TFkA9 + ", inviteDormantUnfilledButtonText=" + this.bsO5Vo + ", inviteDormantUnfilledButtonDeeplink=" + this.sMxPLer + ", isInviteMapperUser=" + this.c1pvtY + ", whatsappMessage=" + this.eImdmIyv + ", note=" + this.mK94T + ")";
    }

    public /* synthetic */ RFQ3AA8(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, boolean z12, boolean z13, String str8, String str9, String str10, boolean z14, boolean z15, boolean z16, boolean z17, String str11, String str12, String str13, String str14, String str15, boolean z18, String str16, String str17, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, z10, z11, z12, z13, str8, str9, str10, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z14, (32768 & i10) != 0 ? false : z15, (65536 & i10) != 0 ? false : z16, (131072 & i10) != 0 ? false : z17, (262144 & i10) != 0 ? null : str11, (524288 & i10) != 0 ? null : str12, (1048576 & i10) != 0 ? null : str13, (2097152 & i10) != 0 ? null : str14, (4194304 & i10) != 0 ? null : str15, (8388608 & i10) != 0 ? false : z18, (16777216 & i10) != 0 ? null : str16, (i10 & 33554432) != 0 ? null : str17);
    }
}
