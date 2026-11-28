package p291jf;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class HicDZW {
    public final String aXYSYCVY;
    public final String dUI84;
    public final Integer eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String jAM6dcNA;
    public final String mTWLV;
    public final String oZ7qYn;
    public final U080F osx7Pl0E;
    public final VVpVRy oyaOvpOs;
    public final String q1ORKN;
    public final Lx1jI qLLw0g;
    public final String rJCQt16;
    public final Bv3FS rjljd6i;
    public final String rtsRj;
    public final String uTIfLNK0;
    public final SFMiYa uYRSwDm;
    public final JQAVH yxejkub;
    public final String zDWsfFRp;
    public final GU39Hcg zPJpxWz;

    public HicDZW(String instrumentName, String str, Integer num, String str2, String str3, U080F u080f, String str4, String str5, Bv3FS bv3FS, GU39Hcg gU39Hcg, Lx1jI lx1jI, String instrumentType, String str6, SFMiYa sFMiYa, JQAVH instrumentItemStatus, String instrumentItemIdentifier, String str7, String str8, String str9, VVpVRy vVpVRy) {
        Intrinsics.checkNotNullParameter(instrumentName, "instrumentName");
        Intrinsics.checkNotNullParameter(instrumentType, "instrumentType");
        Intrinsics.checkNotNullParameter(instrumentItemStatus, "instrumentItemStatus");
        Intrinsics.checkNotNullParameter(instrumentItemIdentifier, "instrumentItemIdentifier");
        this.eszJ2B0a = instrumentName;
        this.aXYSYCVY = str;
        this.eLbhX59K = num;
        this.zDWsfFRp = str2;
        this.ivfTYNl = str3;
        this.osx7Pl0E = u080f;
        this.dUI84 = str4;
        this.oZ7qYn = str5;
        this.rjljd6i = bv3FS;
        this.zPJpxWz = gU39Hcg;
        this.qLLw0g = lx1jI;
        this.q1ORKN = instrumentType;
        this.uTIfLNK0 = str6;
        this.uYRSwDm = sFMiYa;
        this.yxejkub = instrumentItemStatus;
        this.mTWLV = instrumentItemIdentifier;
        this.rJCQt16 = str7;
        this.jAM6dcNA = str8;
        this.rtsRj = str9;
        this.oyaOvpOs = vVpVRy;
    }

    public static /* synthetic */ HicDZW aXYSYCVY(HicDZW hicDZW, String str, String str2, Integer num, String str3, String str4, U080F u080f, String str5, String str6, Bv3FS bv3FS, GU39Hcg gU39Hcg, Lx1jI lx1jI, String str7, String str8, SFMiYa sFMiYa, JQAVH jqavh, String str9, String str10, String str11, String str12, VVpVRy vVpVRy, int i10, Object obj) {
        VVpVRy vVpVRy2;
        String str13;
        String str14 = (i10 & 1) != 0 ? hicDZW.eszJ2B0a : str;
        String str15 = (i10 & 2) != 0 ? hicDZW.aXYSYCVY : str2;
        Integer num2 = (i10 & 4) != 0 ? hicDZW.eLbhX59K : num;
        String str16 = (i10 & 8) != 0 ? hicDZW.zDWsfFRp : str3;
        String str17 = (i10 & 16) != 0 ? hicDZW.ivfTYNl : str4;
        U080F u080f2 = (i10 & 32) != 0 ? hicDZW.osx7Pl0E : u080f;
        String str18 = (i10 & 64) != 0 ? hicDZW.dUI84 : str5;
        String str19 = (i10 & 128) != 0 ? hicDZW.oZ7qYn : str6;
        Bv3FS bv3FS2 = (i10 & 256) != 0 ? hicDZW.rjljd6i : bv3FS;
        GU39Hcg gU39Hcg2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? hicDZW.zPJpxWz : gU39Hcg;
        Lx1jI lx1jI2 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? hicDZW.qLLw0g : lx1jI;
        String str20 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? hicDZW.q1ORKN : str7;
        String str21 = (i10 & 4096) != 0 ? hicDZW.uTIfLNK0 : str8;
        SFMiYa sFMiYa2 = (i10 & 8192) != 0 ? hicDZW.uYRSwDm : sFMiYa;
        String str22 = str14;
        JQAVH jqavh2 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? hicDZW.yxejkub : jqavh;
        String str23 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? hicDZW.mTWLV : str9;
        String str24 = (i10 & 65536) != 0 ? hicDZW.rJCQt16 : str10;
        String str25 = (i10 & 131072) != 0 ? hicDZW.jAM6dcNA : str11;
        String str26 = (i10 & 262144) != 0 ? hicDZW.rtsRj : str12;
        if ((i10 & 524288) != 0) {
            str13 = str26;
            vVpVRy2 = hicDZW.oyaOvpOs;
        } else {
            vVpVRy2 = vVpVRy;
            str13 = str26;
        }
        return hicDZW.eszJ2B0a(str22, str15, num2, str16, str17, u080f2, str18, str19, bv3FS2, gU39Hcg2, lx1jI2, str20, str21, sFMiYa2, jqavh2, str23, str24, str25, str13, vVpVRy2);
    }

    public final JQAVH dUI84() {
        return this.yxejkub;
    }

    public final String eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, hicDZW.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, hicDZW.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, hicDZW.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, hicDZW.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, hicDZW.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, hicDZW.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, hicDZW.dUI84) && Intrinsics.areEqual(this.oZ7qYn, hicDZW.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, hicDZW.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, hicDZW.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, hicDZW.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, hicDZW.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, hicDZW.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, hicDZW.uYRSwDm) && this.yxejkub == hicDZW.yxejkub && Intrinsics.areEqual(this.mTWLV, hicDZW.mTWLV) && Intrinsics.areEqual(this.rJCQt16, hicDZW.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, hicDZW.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, hicDZW.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, hicDZW.oyaOvpOs);
    }

    public final HicDZW eszJ2B0a(String instrumentName, String str, Integer num, String str2, String str3, U080F u080f, String str4, String str5, Bv3FS bv3FS, GU39Hcg gU39Hcg, Lx1jI lx1jI, String instrumentType, String str6, SFMiYa sFMiYa, JQAVH instrumentItemStatus, String instrumentItemIdentifier, String str7, String str8, String str9, VVpVRy vVpVRy) {
        Intrinsics.checkNotNullParameter(instrumentName, "instrumentName");
        Intrinsics.checkNotNullParameter(instrumentType, "instrumentType");
        Intrinsics.checkNotNullParameter(instrumentItemStatus, "instrumentItemStatus");
        Intrinsics.checkNotNullParameter(instrumentItemIdentifier, "instrumentItemIdentifier");
        return new HicDZW(instrumentName, str, num, str2, str3, u080f, str4, str5, bv3FS, gU39Hcg, lx1jI, instrumentType, str6, sFMiYa, instrumentItemStatus, instrumentItemIdentifier, str7, str8, str9, vVpVRy);
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        U080F u080f = this.osx7Pl0E;
        int iHashCode6 = (iHashCode5 + (u080f == null ? 0 : u080f.hashCode())) * 31;
        String str4 = this.dUI84;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.oZ7qYn;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Bv3FS bv3FS = this.rjljd6i;
        int iHashCode9 = (iHashCode8 + (bv3FS == null ? 0 : bv3FS.hashCode())) * 31;
        GU39Hcg gU39Hcg = this.zPJpxWz;
        int iHashCode10 = (iHashCode9 + (gU39Hcg == null ? 0 : gU39Hcg.hashCode())) * 31;
        Lx1jI lx1jI = this.qLLw0g;
        int iHashCode11 = (((iHashCode10 + (lx1jI == null ? 0 : lx1jI.hashCode())) * 31) + this.q1ORKN.hashCode()) * 31;
        String str6 = this.uTIfLNK0;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        SFMiYa sFMiYa = this.uYRSwDm;
        int iHashCode13 = (((((iHashCode12 + (sFMiYa == null ? 0 : sFMiYa.hashCode())) * 31) + this.yxejkub.hashCode()) * 31) + this.mTWLV.hashCode()) * 31;
        String str7 = this.rJCQt16;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.jAM6dcNA;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.rtsRj;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        VVpVRy vVpVRy = this.oyaOvpOs;
        return iHashCode16 + (vVpVRy != null ? vVpVRy.hashCode() : 0);
    }

    public final GU39Hcg ivfTYNl() {
        return this.zPJpxWz;
    }

    public final VVpVRy jAM6dcNA() {
        return this.oyaOvpOs;
    }

    public final String mTWLV() {
        return this.oZ7qYn;
    }

    public final U080F n84TFkA9() {
        return this.osx7Pl0E;
    }

    public final String oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final String osx7Pl0E() {
        return this.mTWLV;
    }

    public final SFMiYa oyaOvpOs() {
        return this.uYRSwDm;
    }

    public final Bv3FS q1ORKN() {
        return this.rjljd6i;
    }

    public final String qLLw0g() {
        return this.uTIfLNK0;
    }

    public final String rJCQt16() {
        return this.rtsRj;
    }

    public final Lx1jI rjljd6i() {
        return this.qLLw0g;
    }

    public final String rtsRj() {
        return this.q1ORKN;
    }

    public String toString() {
        return "InstrumentItem(instrumentName=" + this.eszJ2B0a + ", instrumentLogo=" + this.aXYSYCVY + ", instrumentBankLogoResID=" + this.eLbhX59K + ", fallbackBankLogoImage=" + this.zDWsfFRp + ", instrumentIfsc=" + this.ivfTYNl + ", instrumentUIState=" + this.osx7Pl0E + ", instrumentSubHeader=" + this.dUI84 + ", instrumentSubHeaderHex=" + this.oZ7qYn + ", instrumentPromo=" + this.rjljd6i + ", instrumentEduWidget=" + this.zPJpxWz + ", instrumentMetaInfo=" + this.qLLw0g + ", instrumentType=" + this.q1ORKN + ", instrumentPaymentMode=" + this.uTIfLNK0 + ", instrumentUIFlags=" + this.uYRSwDm + ", instrumentItemStatus=" + this.yxejkub + ", instrumentItemIdentifier=" + this.mTWLV + ", instrumentStyle=" + this.rJCQt16 + ", instrumentSubHeader2=" + this.jAM6dcNA + ", instrumentSubHeaderHex2=" + this.rtsRj + ", instrumentTag=" + this.oyaOvpOs + ")";
    }

    public final String uTIfLNK0() {
        return this.rJCQt16;
    }

    public final String uYRSwDm() {
        return this.dUI84;
    }

    public final String yxejkub() {
        return this.jAM6dcNA;
    }

    public final Integer zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final String zPJpxWz() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ HicDZW(String str, String str2, Integer num, String str3, String str4, U080F u080f, String str5, String str6, Bv3FS bv3FS, GU39Hcg gU39Hcg, Lx1jI lx1jI, String str7, String str8, SFMiYa sFMiYa, JQAVH jqavh, String str9, String str10, String str11, String str12, VVpVRy vVpVRy, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : u080f, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : bv3FS, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : gU39Hcg, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : lx1jI, str7, str8, (i10 & 8192) != 0 ? null : sFMiYa, jqavh, str9, (65536 & i10) != 0 ? null : str10, (131072 & i10) != 0 ? null : str11, (262144 & i10) != 0 ? null : str12, (i10 & 524288) != 0 ? null : vVpVRy);
    }
}
