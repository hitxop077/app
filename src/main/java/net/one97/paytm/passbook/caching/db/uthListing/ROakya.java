package net.one97.paytm.passbook.caching.db.uthListing;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class ROakya {
    public Integer aNB31q;
    public String aXYSYCVY;
    public String bsO5Vo;
    public String c1pvtY;
    public final Integer ceTXybVl;
    public String d3penA;
    public String dUI84;
    public Integer eImdmIyv;
    public Double eLbhX59K;
    public int eTQUrp;
    public String egsKh;
    public String eszJ2B0a;
    public String f4bPf;
    public Long fIz14cTt;
    public String fk0tr;
    public String gA0EO;
    public String ivfTYNl;
    public String jAM6dcNA;
    public String jdF33N;
    public String m7KrVcu;
    public Boolean mK94T;
    public String mTWLV;
    public Boolean myMyVU;
    public Boolean n84TFkA9;
    public int nyeBEo;
    public String oZ7qYn;
    public String osx7Pl0E;
    public String oyaOvpOs;
    public Integer q1ORKN;
    public String qLLw0g;
    public String rJCQt16;
    public Integer rjljd6i;
    public String rrOpSI;
    public String rtsRj;
    public String sMxPLer;
    public Long sVizei;
    public Boolean sgXstV;
    public Boolean uTIfLNK0;
    public Long uYRSwDm;
    public Integer wtGiK9b;
    public Integer ydGaB1bU;
    public long yxejkub;
    public String z3luKc;
    public Integer zDWsfFRp;
    public String zPJpxWz;

    public ROakya(String txnId, String sourceTxnId, Double d10, Integer num, String str, String str2, String str3, String str4, Integer num2, String str5, String str6, Integer num3, Boolean bool, Long l10, long j10, String str7, String str8, String str9, String str10, String str11, Boolean bool2, String str12, String str13, String str14, Integer num4, Boolean bool3, int i10, int i11, Integer num5, String str15, String str16, String str17, String verticalId, String str18, Integer num6, String str19, String str20, Boolean bool4, Boolean bool5, Integer num7, Integer num8, Long l11, Long l12, String str21, String str22) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.eszJ2B0a = txnId;
        this.aXYSYCVY = sourceTxnId;
        this.eLbhX59K = d10;
        this.zDWsfFRp = num;
        this.ivfTYNl = str;
        this.osx7Pl0E = str2;
        this.dUI84 = str3;
        this.oZ7qYn = str4;
        this.rjljd6i = num2;
        this.zPJpxWz = str5;
        this.qLLw0g = str6;
        this.q1ORKN = num3;
        this.uTIfLNK0 = bool;
        this.uYRSwDm = l10;
        this.yxejkub = j10;
        this.mTWLV = str7;
        this.rJCQt16 = str8;
        this.jAM6dcNA = str9;
        this.rtsRj = str10;
        this.oyaOvpOs = str11;
        this.n84TFkA9 = bool2;
        this.bsO5Vo = str12;
        this.sMxPLer = str13;
        this.c1pvtY = str14;
        this.eImdmIyv = num4;
        this.mK94T = bool3;
        this.eTQUrp = i10;
        this.nyeBEo = i11;
        this.wtGiK9b = num5;
        this.jdF33N = str15;
        this.gA0EO = str16;
        this.fk0tr = str17;
        this.z3luKc = verticalId;
        this.egsKh = str18;
        this.ceTXybVl = num6;
        this.d3penA = str19;
        this.f4bPf = str20;
        this.myMyVU = bool4;
        this.sgXstV = bool5;
        this.ydGaB1bU = num7;
        this.aNB31q = num8;
        this.fIz14cTt = l11;
        this.sVizei = l12;
        this.m7KrVcu = str21;
        this.rrOpSI = str22;
    }

    public final Integer aNB31q() {
        return this.eImdmIyv;
    }

    public final Boolean aXYSYCVY() {
        return this.myMyVU;
    }

    public final String bsO5Vo() {
        return this.rrOpSI;
    }

    public final String c1pvtY() {
        return this.bsO5Vo;
    }

    public final Integer ceTXybVl() {
        return this.q1ORKN;
    }

    public final long d3penA() {
        return this.yxejkub;
    }

    public final Long dUI84() {
        return this.uYRSwDm;
    }

    public final String eImdmIyv() {
        return this.c1pvtY;
    }

    public final Boolean eLbhX59K() {
        return this.sgXstV;
    }

    public final String eTQUrp() {
        return this.oZ7qYn;
    }

    public final String egsKh() {
        return this.rJCQt16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ROakya)) {
            return false;
        }
        ROakya rOakya = (ROakya) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rOakya.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rOakya.aXYSYCVY) && Intrinsics.areEqual((Object) this.eLbhX59K, (Object) rOakya.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, rOakya.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, rOakya.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, rOakya.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, rOakya.dUI84) && Intrinsics.areEqual(this.oZ7qYn, rOakya.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, rOakya.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, rOakya.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, rOakya.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, rOakya.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, rOakya.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, rOakya.uYRSwDm) && this.yxejkub == rOakya.yxejkub && Intrinsics.areEqual(this.mTWLV, rOakya.mTWLV) && Intrinsics.areEqual(this.rJCQt16, rOakya.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, rOakya.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, rOakya.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, rOakya.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, rOakya.n84TFkA9) && Intrinsics.areEqual(this.bsO5Vo, rOakya.bsO5Vo) && Intrinsics.areEqual(this.sMxPLer, rOakya.sMxPLer) && Intrinsics.areEqual(this.c1pvtY, rOakya.c1pvtY) && Intrinsics.areEqual(this.eImdmIyv, rOakya.eImdmIyv) && Intrinsics.areEqual(this.mK94T, rOakya.mK94T) && this.eTQUrp == rOakya.eTQUrp && this.nyeBEo == rOakya.nyeBEo && Intrinsics.areEqual(this.wtGiK9b, rOakya.wtGiK9b) && Intrinsics.areEqual(this.jdF33N, rOakya.jdF33N) && Intrinsics.areEqual(this.gA0EO, rOakya.gA0EO) && Intrinsics.areEqual(this.fk0tr, rOakya.fk0tr) && Intrinsics.areEqual(this.z3luKc, rOakya.z3luKc) && Intrinsics.areEqual(this.egsKh, rOakya.egsKh) && Intrinsics.areEqual(this.ceTXybVl, rOakya.ceTXybVl) && Intrinsics.areEqual(this.d3penA, rOakya.d3penA) && Intrinsics.areEqual(this.f4bPf, rOakya.f4bPf) && Intrinsics.areEqual(this.myMyVU, rOakya.myMyVU) && Intrinsics.areEqual(this.sgXstV, rOakya.sgXstV) && Intrinsics.areEqual(this.ydGaB1bU, rOakya.ydGaB1bU) && Intrinsics.areEqual(this.aNB31q, rOakya.aNB31q) && Intrinsics.areEqual(this.fIz14cTt, rOakya.fIz14cTt) && Intrinsics.areEqual(this.sVizei, rOakya.sVizei) && Intrinsics.areEqual(this.m7KrVcu, rOakya.m7KrVcu) && Intrinsics.areEqual(this.rrOpSI, rOakya.rrOpSI);
    }

    public final Double eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final String f4bPf() {
        return this.eszJ2B0a;
    }

    public final String fIz14cTt() {
        return this.jAM6dcNA;
    }

    public final String fk0tr() {
        return this.qLLw0g;
    }

    public final Integer gA0EO() {
        return this.rjljd6i;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        Double d10 = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Integer num = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.ivfTYNl;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.osx7Pl0E;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dUI84;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.oZ7qYn;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.rjljd6i;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.zPJpxWz;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.qLLw0g;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num3 = this.q1ORKN;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.uTIfLNK0;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l10 = this.uYRSwDm;
        int iHashCode13 = (((iHashCode12 + (l10 == null ? 0 : l10.hashCode())) * 31) + Long.hashCode(this.yxejkub)) * 31;
        String str7 = this.mTWLV;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.rJCQt16;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.jAM6dcNA;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.rtsRj;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.oyaOvpOs;
        int iHashCode18 = (iHashCode17 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool2 = this.n84TFkA9;
        int iHashCode19 = (iHashCode18 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str12 = this.bsO5Vo;
        int iHashCode20 = (iHashCode19 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.sMxPLer;
        int iHashCode21 = (iHashCode20 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.c1pvtY;
        int iHashCode22 = (iHashCode21 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Integer num4 = this.eImdmIyv;
        int iHashCode23 = (iHashCode22 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool3 = this.mK94T;
        int iHashCode24 = (((((iHashCode23 + (bool3 == null ? 0 : bool3.hashCode())) * 31) + Integer.hashCode(this.eTQUrp)) * 31) + Integer.hashCode(this.nyeBEo)) * 31;
        Integer num5 = this.wtGiK9b;
        int iHashCode25 = (iHashCode24 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str15 = this.jdF33N;
        int iHashCode26 = (iHashCode25 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.gA0EO;
        int iHashCode27 = (iHashCode26 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.fk0tr;
        int iHashCode28 = (((iHashCode27 + (str17 == null ? 0 : str17.hashCode())) * 31) + this.z3luKc.hashCode()) * 31;
        String str18 = this.egsKh;
        int iHashCode29 = (iHashCode28 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Integer num6 = this.ceTXybVl;
        int iHashCode30 = (iHashCode29 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str19 = this.d3penA;
        int iHashCode31 = (iHashCode30 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.f4bPf;
        int iHashCode32 = (iHashCode31 + (str20 == null ? 0 : str20.hashCode())) * 31;
        Boolean bool4 = this.myMyVU;
        int iHashCode33 = (iHashCode32 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.sgXstV;
        int iHashCode34 = (iHashCode33 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Integer num7 = this.ydGaB1bU;
        int iHashCode35 = (iHashCode34 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.aNB31q;
        int iHashCode36 = (iHashCode35 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Long l11 = this.fIz14cTt;
        int iHashCode37 = (iHashCode36 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.sVizei;
        int iHashCode38 = (iHashCode37 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str21 = this.m7KrVcu;
        int iHashCode39 = (iHashCode38 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.rrOpSI;
        return iHashCode39 + (str22 != null ? str22.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.mTWLV;
    }

    public final String jAM6dcNA() {
        return this.d3penA;
    }

    public final String jdF33N() {
        return this.aXYSYCVY;
    }

    public final Boolean m7KrVcu() {
        return this.n84TFkA9;
    }

    public final String mK94T() {
        return this.rtsRj;
    }

    public final String mTWLV() {
        return this.fk0tr;
    }

    public final Integer myMyVU() {
        return this.zDWsfFRp;
    }

    public final String n84TFkA9() {
        return this.m7KrVcu;
    }

    public final Integer nyeBEo() {
        return this.ydGaB1bU;
    }

    public final String oZ7qYn() {
        return this.sMxPLer;
    }

    public final int osx7Pl0E() {
        return this.nyeBEo;
    }

    public final String oyaOvpOs() {
        return this.dUI84;
    }

    public final Integer q1ORKN() {
        return this.wtGiK9b;
    }

    public final Integer qLLw0g() {
        return this.ceTXybVl;
    }

    public final String rJCQt16() {
        return this.egsKh;
    }

    public final String rjljd6i() {
        return this.gA0EO;
    }

    public final Boolean rrOpSI() {
        return this.mK94T;
    }

    public final String rtsRj() {
        return this.f4bPf;
    }

    public final String sMxPLer() {
        return this.zPJpxWz;
    }

    public final String sVizei() {
        return this.z3luKc;
    }

    public final int sgXstV() {
        return this.eTQUrp;
    }

    public String toString() {
        return "UthListingEntity(txnId=" + this.eszJ2B0a + ", sourceTxnId=" + this.aXYSYCVY + ", amount=" + this.eLbhX59K + ", txnIndicator=" + this.zDWsfFRp + ", identifier=" + this.ivfTYNl + ", countryCode=" + this.osx7Pl0E + ", mobileNumber=" + this.dUI84 + ", secondPartyInfo=" + this.oZ7qYn + ", statusKey=" + this.rjljd6i + ", narration=" + this.zPJpxWz + ", streamSource=" + this.qLLw0g + ", txnCategory=" + this.q1ORKN + ", maskAmount=" + this.uTIfLNK0 + ", docUpdatedDate=" + this.uYRSwDm + ", txnDate=" + this.yxejkub + ", ctasMap=" + this.mTWLV + ", txnActionLabel=" + this.rJCQt16 + ", userInstrumentInfo=" + this.jAM6dcNA + ", searchableStrings=" + this.rtsRj + ", txnTag=" + this.oyaOvpOs + ", isHiddenTxn=" + this.n84TFkA9 + ", remarks=" + this.bsO5Vo + ", errorCode=" + this.sMxPLer + ", repeatPaymentUrl=" + this.c1pvtY + ", txnType=" + this.eImdmIyv + ", isSelfTransfer=" + this.mK94T + ", txnMode=" + this.eTQUrp + ", dedupeCategory=" + this.nyeBEo + ", localTxnValidity=" + this.wtGiK9b + ", transactionInstrument=" + this.jdF33N + ", firstPartyInfo=" + this.gA0EO + ", message=" + this.fk0tr + ", verticalId=" + this.z3luKc + ", metaData=" + this.egsKh + ", instrumentResId=" + this.ceTXybVl + ", metaData_info_1=" + this.d3penA + ", metaData_info_2=" + this.f4bPf + ", boolFlag_1=" + this.myMyVU + ", boolFlag_2=" + this.sgXstV + ", shortIntValue_1=" + this.ydGaB1bU + ", shortIntValue_2=" + this.aNB31q + ", longIntValue_1=" + this.fIz14cTt + ", longIntValue_2=" + this.sVizei + ", modelData_1=" + this.m7KrVcu + ", modelData_2=" + this.rrOpSI + ")";
    }

    public final Long uTIfLNK0() {
        return this.fIz14cTt;
    }

    public final Long uYRSwDm() {
        return this.sVizei;
    }

    public final Integer wtGiK9b() {
        return this.aNB31q;
    }

    public final String ydGaB1bU() {
        return this.oyaOvpOs;
    }

    public final Boolean yxejkub() {
        return this.uTIfLNK0;
    }

    public final String z3luKc() {
        return this.jdF33N;
    }

    public final String zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public final String zPJpxWz() {
        return this.ivfTYNl;
    }

    public /* synthetic */ ROakya(String str, String str2, Double d10, Integer num, String str3, String str4, String str5, String str6, Integer num2, String str7, String str8, Integer num3, Boolean bool, Long l10, long j10, String str9, String str10, String str11, String str12, String str13, Boolean bool2, String str14, String str15, String str16, Integer num4, Boolean bool3, int i10, int i11, Integer num5, String str17, String str18, String str19, String str20, String str21, Integer num6, String str22, String str23, Boolean bool4, Boolean bool5, Integer num7, Integer num8, Long l11, Long l12, String str24, String str25, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, d10, num, (i12 & 16) != 0 ? null : str3, (i12 & 32) != 0 ? null : str4, (i12 & 64) != 0 ? null : str5, str6, num2, str7, str8, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : num3, bool, (i12 & 8192) != 0 ? 0L : l10, (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? 0L : j10, str9, str10, (131072 & i12) != 0 ? null : str11, (262144 & i12) != 0 ? null : str12, (524288 & i12) != 0 ? null : str13, (1048576 & i12) != 0 ? null : bool2, (2097152 & i12) != 0 ? null : str14, (4194304 & i12) != 0 ? null : str15, (8388608 & i12) != 0 ? null : str16, (16777216 & i12) != 0 ? null : num4, (33554432 & i12) != 0 ? null : bool3, (67108864 & i12) != 0 ? 0 : i10, (134217728 & i12) != 0 ? 0 : i11, (268435456 & i12) != 0 ? null : num5, (536870912 & i12) != 0 ? null : str17, (1073741824 & i12) != 0 ? null : str18, (i12 & Integer.MIN_VALUE) != 0 ? null : str19, str20, (i13 & 2) != 0 ? null : str21, (i13 & 4) != 0 ? null : num6, (i13 & 8) != 0 ? null : str22, (i13 & 16) != 0 ? null : str23, (i13 & 32) != 0 ? null : bool4, (i13 & 64) != 0 ? null : bool5, (i13 & 128) != 0 ? null : num7, (i13 & 256) != 0 ? null : num8, (i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : l11, (i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : l12, (i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str24, (i13 & 4096) != 0 ? null : str25);
    }
}
