package p141ei;

import Hg.CtasMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd {
    public final Integer aXYSYCVY;
    public final String bsO5Vo;
    public final Boolean c1pvtY;
    public final String dUI84;
    public final AAnYcst eLbhX59K;
    public final Double eszJ2B0a;
    public final String ivfTYNl;
    public final Boolean jAM6dcNA;
    public final Integer mTWLV;
    public final Integer n84TFkA9;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final String oyaOvpOs;
    public final CtasMap q1ORKN;
    public final Boolean qLLw0g;
    public final List rJCQt16;
    public final Long rjljd6i;
    public final String rtsRj;
    public final String sMxPLer;
    public final long uTIfLNK0;
    public final String uYRSwDm;
    public final List yxejkub;
    public final Integer zDWsfFRp;
    public final String zPJpxWz;

    public N1vNRFSd(Double d10, Integer num, AAnYcst aAnYcst, Integer num2, String str, String str2, String txnId, String sourceTxnId, Long l10, String str3, Boolean bool, CtasMap ctasMap, long j10, String str4, List list, Integer num3, List list2, Boolean bool2, String str5, String str6, Integer num4, String str7, String verticalId, Boolean bool3) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.eszJ2B0a = d10;
        this.aXYSYCVY = num;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = num2;
        this.ivfTYNl = str;
        this.osx7Pl0E = str2;
        this.dUI84 = txnId;
        this.oZ7qYn = sourceTxnId;
        this.rjljd6i = l10;
        this.zPJpxWz = str3;
        this.qLLw0g = bool;
        this.q1ORKN = ctasMap;
        this.uTIfLNK0 = j10;
        this.uYRSwDm = str4;
        this.yxejkub = list;
        this.mTWLV = num3;
        this.rJCQt16 = list2;
        this.jAM6dcNA = bool2;
        this.rtsRj = str5;
        this.oyaOvpOs = str6;
        this.n84TFkA9 = num4;
        this.bsO5Vo = str7;
        this.sMxPLer = verticalId;
        this.c1pvtY = bool3;
    }

    public final String aXYSYCVY() {
        return this.rtsRj;
    }

    public final String dUI84() {
        return this.dUI84;
    }

    public final AAnYcst eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual((Object) this.eszJ2B0a, (Object) n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, n1vNRFSd.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, n1vNRFSd.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, n1vNRFSd.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, n1vNRFSd.dUI84) && Intrinsics.areEqual(this.oZ7qYn, n1vNRFSd.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, n1vNRFSd.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, n1vNRFSd.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, n1vNRFSd.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, n1vNRFSd.q1ORKN) && this.uTIfLNK0 == n1vNRFSd.uTIfLNK0 && Intrinsics.areEqual(this.uYRSwDm, n1vNRFSd.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, n1vNRFSd.yxejkub) && Intrinsics.areEqual(this.mTWLV, n1vNRFSd.mTWLV) && Intrinsics.areEqual(this.rJCQt16, n1vNRFSd.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, n1vNRFSd.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, n1vNRFSd.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, n1vNRFSd.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, n1vNRFSd.n84TFkA9) && Intrinsics.areEqual(this.bsO5Vo, n1vNRFSd.bsO5Vo) && Intrinsics.areEqual(this.sMxPLer, n1vNRFSd.sMxPLer) && Intrinsics.areEqual(this.c1pvtY, n1vNRFSd.c1pvtY);
    }

    public final Double eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        Double d10 = this.eszJ2B0a;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Integer num = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        AAnYcst aAnYcst = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (aAnYcst == null ? 0 : aAnYcst.hashCode())) * 31;
        Integer num2 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.osx7Pl0E;
        int iHashCode6 = (((((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31;
        Long l10 = this.rjljd6i;
        int iHashCode7 = (iHashCode6 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str3 = this.zPJpxWz;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.qLLw0g;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        CtasMap ctasMap = this.q1ORKN;
        int iHashCode10 = (((iHashCode9 + (ctasMap == null ? 0 : ctasMap.hashCode())) * 31) + Long.hashCode(this.uTIfLNK0)) * 31;
        String str4 = this.uYRSwDm;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List list = this.yxejkub;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num3 = this.mTWLV;
        int iHashCode13 = (iHashCode12 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List list2 = this.rJCQt16;
        int iHashCode14 = (iHashCode13 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool2 = this.jAM6dcNA;
        int iHashCode15 = (iHashCode14 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str5 = this.rtsRj;
        int iHashCode16 = (iHashCode15 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.oyaOvpOs;
        int iHashCode17 = (iHashCode16 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num4 = this.n84TFkA9;
        int iHashCode18 = (iHashCode17 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str7 = this.bsO5Vo;
        int iHashCode19 = (((iHashCode18 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.sMxPLer.hashCode()) * 31;
        Boolean bool3 = this.c1pvtY;
        return iHashCode19 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.zPJpxWz;
    }

    public final Integer oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final long osx7Pl0E() {
        return this.uTIfLNK0;
    }

    public final List rjljd6i() {
        return this.yxejkub;
    }

    public String toString() {
        return "UTHLedger(amount=" + this.eszJ2B0a + ", txnIndicator=" + this.aXYSYCVY + ", secondPartyInfo=" + this.eLbhX59K + ", statusKey=" + this.zDWsfFRp + ", narration=" + this.ivfTYNl + ", txnTag=" + this.osx7Pl0E + ", txnId=" + this.dUI84 + ", sourceTxnId=" + this.oZ7qYn + ", docUpdatedDate=" + this.rjljd6i + ", streamSource=" + this.zPJpxWz + ", maskAmount=" + this.qLLw0g + ", ctasMap=" + this.q1ORKN + ", txnDate=" + this.uTIfLNK0 + ", txnActionLabel=" + this.uYRSwDm + ", userInstrumentInfo=" + this.yxejkub + ", txnCategory=" + this.mTWLV + ", searchAbleStrings=" + this.rJCQt16 + ", isHiddenTxn=" + this.jAM6dcNA + ", remarks=" + this.rtsRj + ", errorCode=" + this.oyaOvpOs + ", txnType=" + this.n84TFkA9 + ", repeatPaymentUrl=" + this.bsO5Vo + ", verticalId=" + this.sMxPLer + ", isSelfTransfer=" + this.c1pvtY + ")";
    }

    public final Integer zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public final Boolean zPJpxWz() {
        return this.jAM6dcNA;
    }
}
