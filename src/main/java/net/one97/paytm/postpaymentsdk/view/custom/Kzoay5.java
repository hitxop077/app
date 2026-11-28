package net.one97.paytm.postpaymentsdk.view.custom;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.model.InternationalTxnDetails;
import net.one97.paytm.postpaymentsdk.model.PaymentBreakupCard;
import net.one97.paytm.postpaymentsdk.model.PaymentSummaryCard;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Kzoay5 {
    public final String aXYSYCVY;
    public final boolean bsO5Vo;
    public final boolean c1pvtY;
    public final String dUI84;
    public final String eImdmIyv;
    public final String eLbhX59K;
    public final List eTQUrp;
    public final String eszJ2B0a;
    public final String fk0tr;
    public final String gA0EO;
    public final String ivfTYNl;
    public final String jAM6dcNA;
    public final PaymentBreakupCard jdF33N;
    public final String mK94T;
    public final Integer mTWLV;
    public final List n84TFkA9;
    public final String nyeBEo;
    public final String oZ7qYn;
    public final boolean osx7Pl0E;
    public final String oyaOvpOs;
    public final boolean q1ORKN;
    public final String qLLw0g;
    public final String rJCQt16;
    public final InternationalTxnDetails rjljd6i;
    public final String rtsRj;
    public final boolean sMxPLer;
    public final String uTIfLNK0;
    public final String uYRSwDm;
    public final PaymentSummaryCard wtGiK9b;
    public final String yxejkub;
    public final boolean z3luKc;
    public final Integer zDWsfFRp;
    public final String zPJpxWz;

    public Kzoay5(String receiverName, String str, String str2, Integer num, String amountText, boolean z10, String str3, String str4, InternationalTxnDetails internationalTxnDetails, String str5, String statusLabel, boolean z11, String timestampText, String str6, String str7, Integer num2, String str8, String receiverNameForInitials, String str9, String str10, List ctaList, boolean z12, boolean z13, boolean z14, String str11, String str12, List fromSectionMeta, String str13, PaymentSummaryCard paymentSummaryCard, PaymentBreakupCard paymentBreakupCard, String str14, String str15, boolean z15) {
        Intrinsics.checkNotNullParameter(receiverName, "receiverName");
        Intrinsics.checkNotNullParameter(amountText, "amountText");
        Intrinsics.checkNotNullParameter(statusLabel, "statusLabel");
        Intrinsics.checkNotNullParameter(timestampText, "timestampText");
        Intrinsics.checkNotNullParameter(receiverNameForInitials, "receiverNameForInitials");
        Intrinsics.checkNotNullParameter(ctaList, "ctaList");
        Intrinsics.checkNotNullParameter(fromSectionMeta, "fromSectionMeta");
        this.eszJ2B0a = receiverName;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = num;
        this.ivfTYNl = amountText;
        this.osx7Pl0E = z10;
        this.dUI84 = str3;
        this.oZ7qYn = str4;
        this.rjljd6i = internationalTxnDetails;
        this.zPJpxWz = str5;
        this.qLLw0g = statusLabel;
        this.q1ORKN = z11;
        this.uTIfLNK0 = timestampText;
        this.uYRSwDm = str6;
        this.yxejkub = str7;
        this.mTWLV = num2;
        this.rJCQt16 = str8;
        this.jAM6dcNA = receiverNameForInitials;
        this.rtsRj = str9;
        this.oyaOvpOs = str10;
        this.n84TFkA9 = ctaList;
        this.bsO5Vo = z12;
        this.sMxPLer = z13;
        this.c1pvtY = z14;
        this.eImdmIyv = str11;
        this.mK94T = str12;
        this.eTQUrp = fromSectionMeta;
        this.nyeBEo = str13;
        this.wtGiK9b = paymentSummaryCard;
        this.jdF33N = paymentBreakupCard;
        this.gA0EO = str14;
        this.fk0tr = str15;
        this.z3luKc = z15;
    }

    public final String aXYSYCVY() {
        return this.zPJpxWz;
    }

    public final String bsO5Vo() {
        return this.uTIfLNK0;
    }

    public final boolean c1pvtY() {
        return this.osx7Pl0E;
    }

    public final String dUI84() {
        return this.gA0EO;
    }

    public final List eLbhX59K() {
        return this.n84TFkA9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Kzoay5)) {
            return false;
        }
        Kzoay5 kzoay5 = (Kzoay5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, kzoay5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, kzoay5.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, kzoay5.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, kzoay5.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, kzoay5.ivfTYNl) && this.osx7Pl0E == kzoay5.osx7Pl0E && Intrinsics.areEqual(this.dUI84, kzoay5.dUI84) && Intrinsics.areEqual(this.oZ7qYn, kzoay5.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, kzoay5.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, kzoay5.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, kzoay5.qLLw0g) && this.q1ORKN == kzoay5.q1ORKN && Intrinsics.areEqual(this.uTIfLNK0, kzoay5.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, kzoay5.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, kzoay5.yxejkub) && Intrinsics.areEqual(this.mTWLV, kzoay5.mTWLV) && Intrinsics.areEqual(this.rJCQt16, kzoay5.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, kzoay5.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, kzoay5.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, kzoay5.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, kzoay5.n84TFkA9) && this.bsO5Vo == kzoay5.bsO5Vo && this.sMxPLer == kzoay5.sMxPLer && this.c1pvtY == kzoay5.c1pvtY && Intrinsics.areEqual(this.eImdmIyv, kzoay5.eImdmIyv) && Intrinsics.areEqual(this.mK94T, kzoay5.mK94T) && Intrinsics.areEqual(this.eTQUrp, kzoay5.eTQUrp) && Intrinsics.areEqual(this.nyeBEo, kzoay5.nyeBEo) && Intrinsics.areEqual(this.wtGiK9b, kzoay5.wtGiK9b) && Intrinsics.areEqual(this.jdF33N, kzoay5.jdF33N) && Intrinsics.areEqual(this.gA0EO, kzoay5.gA0EO) && Intrinsics.areEqual(this.fk0tr, kzoay5.fk0tr) && this.z3luKc == kzoay5.z3luKc;
    }

    public final String eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.zDWsfFRp;
        int iHashCode4 = (((((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31) + this.ivfTYNl.hashCode()) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31;
        String str3 = this.dUI84;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.oZ7qYn;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        InternationalTxnDetails internationalTxnDetails = this.rjljd6i;
        int iHashCode7 = (iHashCode6 + (internationalTxnDetails == null ? 0 : internationalTxnDetails.hashCode())) * 31;
        String str5 = this.zPJpxWz;
        int iHashCode8 = (((((((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.qLLw0g.hashCode()) * 31) + Boolean.hashCode(this.q1ORKN)) * 31) + this.uTIfLNK0.hashCode()) * 31;
        String str6 = this.uYRSwDm;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.yxejkub;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num2 = this.mTWLV;
        int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str8 = this.rJCQt16;
        int iHashCode12 = (((iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.jAM6dcNA.hashCode()) * 31;
        String str9 = this.rtsRj;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.oyaOvpOs;
        int iHashCode14 = (((((((((iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.n84TFkA9.hashCode()) * 31) + Boolean.hashCode(this.bsO5Vo)) * 31) + Boolean.hashCode(this.sMxPLer)) * 31) + Boolean.hashCode(this.c1pvtY)) * 31;
        String str11 = this.eImdmIyv;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.mK94T;
        int iHashCode16 = (((iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31) + this.eTQUrp.hashCode()) * 31;
        String str13 = this.nyeBEo;
        int iHashCode17 = (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31;
        PaymentSummaryCard paymentSummaryCard = this.wtGiK9b;
        int iHashCode18 = (iHashCode17 + (paymentSummaryCard == null ? 0 : paymentSummaryCard.hashCode())) * 31;
        PaymentBreakupCard paymentBreakupCard = this.jdF33N;
        int iHashCode19 = (iHashCode18 + (paymentBreakupCard == null ? 0 : paymentBreakupCard.hashCode())) * 31;
        String str14 = this.gA0EO;
        int iHashCode20 = (iHashCode19 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.fk0tr;
        return ((iHashCode20 + (str15 != null ? str15.hashCode() : 0)) * 31) + Boolean.hashCode(this.z3luKc);
    }

    public final String ivfTYNl() {
        return this.oZ7qYn;
    }

    public final boolean jAM6dcNA() {
        return this.sMxPLer;
    }

    public final String mTWLV() {
        return this.yxejkub;
    }

    public final String n84TFkA9() {
        return this.qLLw0g;
    }

    public final String oZ7qYn() {
        return this.fk0tr;
    }

    public final String osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final boolean oyaOvpOs() {
        return this.q1ORKN;
    }

    public final String q1ORKN() {
        return this.oyaOvpOs;
    }

    public final String qLLw0g() {
        return this.rtsRj;
    }

    public final String rJCQt16() {
        return this.uYRSwDm;
    }

    public final PaymentBreakupCard rjljd6i() {
        return this.jdF33N;
    }

    public final boolean rtsRj() {
        return this.bsO5Vo;
    }

    public final Integer sMxPLer() {
        return this.mTWLV;
    }

    public String toString() {
        return "PrimaryCardRevampUiState(receiverName=" + this.eszJ2B0a + ", instrumentDesc=" + this.aXYSYCVY + ", instrumentLogoUrl=" + this.eLbhX59K + ", instrumentLogoRes=" + this.zDWsfFRp + ", amountText=" + this.ivfTYNl + ", isInternational=" + this.osx7Pl0E + ", currencyPrefix=" + this.dUI84 + ", inrEquivalentText=" + this.oZ7qYn + ", internationalDetails=" + this.rjljd6i + ", convenienceFee=" + this.zPJpxWz + ", statusLabel=" + this.qLLw0g + ", showSuccessStatus=" + this.q1ORKN + ", timestampText=" + this.uTIfLNK0 + ", referencePrefix=" + this.uYRSwDm + ", referenceNo=" + this.yxejkub + ", verifiedMerchantLogo=" + this.mTWLV + ", receiverImageUrl=" + this.rJCQt16 + ", receiverNameForInitials=" + this.jAM6dcNA + ", profileBgColor=" + this.rtsRj + ", profileTextColor=" + this.oyaOvpOs + ", ctaList=" + this.n84TFkA9 + ", showBrandBand=" + this.bsO5Vo + ", showBottomSpacer=" + this.sMxPLer + ", showSparkAnim=" + this.c1pvtY + ", expandedUpiRefLabel=" + this.eImdmIyv + ", expandedUpiRefValue=" + this.mK94T + ", fromSectionMeta=" + this.eTQUrp + ", commentMessage=" + this.nyeBEo + ", paymentSummaryCard=" + this.wtGiK9b + ", paymentBreakupCard=" + this.jdF33N + ", payeeBankUrl=" + this.gA0EO + ", payerLogoUrl=" + this.fk0tr + ", hasExpandableContent=" + this.z3luKc + ")";
    }

    public final String uTIfLNK0() {
        return this.rJCQt16;
    }

    public final String uYRSwDm() {
        return this.eszJ2B0a;
    }

    public final String yxejkub() {
        return this.jAM6dcNA;
    }

    public final String zDWsfFRp() {
        return this.dUI84;
    }

    public final PaymentSummaryCard zPJpxWz() {
        return this.wtGiK9b;
    }
}
