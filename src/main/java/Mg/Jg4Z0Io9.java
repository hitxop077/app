package Mg;

import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Jg4Z0Io9 {
    public String aXYSYCVY;
    public String dUI84;
    public String eLbhX59K;
    public Integer eszJ2B0a;
    public String ivfTYNl;
    public List jAM6dcNA;
    public String mTWLV;
    public Integer n84TFkA9;
    public Object oZ7qYn;
    public Integer osx7Pl0E;
    public boolean oyaOvpOs;
    public Integer q1ORKN;
    public Boolean qLLw0g;
    public String rJCQt16;
    public String rjljd6i;
    public boolean rtsRj;
    public Integer uTIfLNK0;
    public Integer uYRSwDm;
    public String yxejkub;
    public String zDWsfFRp;
    public LNd998w zPJpxWz;

    public Jg4Z0Io9(Integer num, String str, String str2, String str3, String str4, Integer num2, String str5, Object obj, String str6, LNd998w lNd998w, Boolean bool, Integer num3, Integer num4, Integer num5, String str7, String str8, String str9, List list, boolean z10, boolean z11, Integer num6) {
        this.eszJ2B0a = num;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = str4;
        this.osx7Pl0E = num2;
        this.dUI84 = str5;
        this.oZ7qYn = obj;
        this.rjljd6i = str6;
        this.zPJpxWz = lNd998w;
        this.qLLw0g = bool;
        this.q1ORKN = num3;
        this.uTIfLNK0 = num4;
        this.uYRSwDm = num5;
        this.yxejkub = str7;
        this.mTWLV = str8;
        this.rJCQt16 = str9;
        this.jAM6dcNA = list;
        this.rtsRj = z10;
        this.oyaOvpOs = z11;
        this.n84TFkA9 = num6;
    }

    public static /* synthetic */ Jg4Z0Io9 aXYSYCVY(Jg4Z0Io9 jg4Z0Io9, Integer num, String str, String str2, String str3, String str4, Integer num2, String str5, Object obj, String str6, LNd998w lNd998w, Boolean bool, Integer num3, Integer num4, Integer num5, String str7, String str8, String str9, List list, boolean z10, boolean z11, Integer num6, int i10, Object obj2) {
        Integer num7;
        boolean z12;
        Integer num8 = (i10 & 1) != 0 ? jg4Z0Io9.eszJ2B0a : num;
        String str10 = (i10 & 2) != 0 ? jg4Z0Io9.aXYSYCVY : str;
        String str11 = (i10 & 4) != 0 ? jg4Z0Io9.eLbhX59K : str2;
        String str12 = (i10 & 8) != 0 ? jg4Z0Io9.zDWsfFRp : str3;
        String str13 = (i10 & 16) != 0 ? jg4Z0Io9.ivfTYNl : str4;
        Integer num9 = (i10 & 32) != 0 ? jg4Z0Io9.osx7Pl0E : num2;
        String str14 = (i10 & 64) != 0 ? jg4Z0Io9.dUI84 : str5;
        Object obj3 = (i10 & 128) != 0 ? jg4Z0Io9.oZ7qYn : obj;
        String str15 = (i10 & 256) != 0 ? jg4Z0Io9.rjljd6i : str6;
        LNd998w lNd998w2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? jg4Z0Io9.zPJpxWz : lNd998w;
        Boolean bool2 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? jg4Z0Io9.qLLw0g : bool;
        Integer num10 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? jg4Z0Io9.q1ORKN : num3;
        Integer num11 = (i10 & 4096) != 0 ? jg4Z0Io9.uTIfLNK0 : num4;
        Integer num12 = (i10 & 8192) != 0 ? jg4Z0Io9.uYRSwDm : num5;
        Integer num13 = num8;
        String str16 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? jg4Z0Io9.yxejkub : str7;
        String str17 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? jg4Z0Io9.mTWLV : str8;
        String str18 = (i10 & 65536) != 0 ? jg4Z0Io9.rJCQt16 : str9;
        List list2 = (i10 & 131072) != 0 ? jg4Z0Io9.jAM6dcNA : list;
        boolean z13 = (i10 & 262144) != 0 ? jg4Z0Io9.rtsRj : z10;
        boolean z14 = (i10 & 524288) != 0 ? jg4Z0Io9.oyaOvpOs : z11;
        if ((i10 & 1048576) != 0) {
            z12 = z14;
            num7 = jg4Z0Io9.n84TFkA9;
        } else {
            num7 = num6;
            z12 = z14;
        }
        return jg4Z0Io9.eszJ2B0a(num13, str10, str11, str12, str13, num9, str14, obj3, str15, lNd998w2, bool2, num10, num11, num12, str16, str17, str18, list2, z13, z12, num7);
    }

    public final boolean bsO5Vo() {
        return this.rtsRj;
    }

    public final void c1pvtY(Integer num) {
        this.uYRSwDm = num;
    }

    public final void ceTXybVl(String str) {
        this.rJCQt16 = str;
    }

    public final void d3penA(Integer num) {
        this.osx7Pl0E = num;
    }

    public final String dUI84() {
        return this.zDWsfFRp;
    }

    public final void eImdmIyv(String str) {
        this.dUI84 = str;
    }

    public final String eLbhX59K() {
        return this.ivfTYNl;
    }

    public final void eTQUrp(String str) {
        this.zDWsfFRp = str;
    }

    public final void egsKh(Integer num) {
        this.q1ORKN = num;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jg4Z0Io9)) {
            return false;
        }
        Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, jg4Z0Io9.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jg4Z0Io9.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, jg4Z0Io9.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, jg4Z0Io9.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, jg4Z0Io9.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, jg4Z0Io9.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, jg4Z0Io9.dUI84) && Intrinsics.areEqual(this.oZ7qYn, jg4Z0Io9.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, jg4Z0Io9.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, jg4Z0Io9.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, jg4Z0Io9.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, jg4Z0Io9.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, jg4Z0Io9.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, jg4Z0Io9.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, jg4Z0Io9.yxejkub) && Intrinsics.areEqual(this.mTWLV, jg4Z0Io9.mTWLV) && Intrinsics.areEqual(this.rJCQt16, jg4Z0Io9.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, jg4Z0Io9.jAM6dcNA) && this.rtsRj == jg4Z0Io9.rtsRj && this.oyaOvpOs == jg4Z0Io9.oyaOvpOs && Intrinsics.areEqual(this.n84TFkA9, jg4Z0Io9.n84TFkA9);
    }

    public final Jg4Z0Io9 eszJ2B0a(Integer num, String str, String str2, String str3, String str4, Integer num2, String str5, Object obj, String str6, LNd998w lNd998w, Boolean bool, Integer num3, Integer num4, Integer num5, String str7, String str8, String str9, List list, boolean z10, boolean z11, Integer num6) {
        return new Jg4Z0Io9(num, str, str2, str3, str4, num2, str5, obj, str6, lNd998w, bool, num3, num4, num5, str7, str8, str9, list, z10, z11, num6);
    }

    public final void f4bPf(String str) {
        this.mTWLV = str;
    }

    public final void fk0tr(Integer num) {
        this.n84TFkA9 = num;
    }

    public final void gA0EO(boolean z10) {
        this.rtsRj = z10;
    }

    public int hashCode() {
        Integer num = this.eszJ2B0a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.osx7Pl0E;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.dUI84;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Object obj = this.oZ7qYn;
        int iHashCode8 = (iHashCode7 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str6 = this.rjljd6i;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        LNd998w lNd998w = this.zPJpxWz;
        int iHashCode10 = (iHashCode9 + (lNd998w == null ? 0 : lNd998w.hashCode())) * 31;
        Boolean bool = this.qLLw0g;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num3 = this.q1ORKN;
        int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.uTIfLNK0;
        int iHashCode13 = (iHashCode12 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.uYRSwDm;
        int iHashCode14 = (iHashCode13 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str7 = this.yxejkub;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.mTWLV;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.rJCQt16;
        int iHashCode17 = (iHashCode16 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List list = this.jAM6dcNA;
        int iHashCode18 = (((((iHashCode17 + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.rtsRj)) * 31) + Boolean.hashCode(this.oyaOvpOs)) * 31;
        Integer num6 = this.n84TFkA9;
        return iHashCode18 + (num6 != null ? num6.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.dUI84;
    }

    public final String jAM6dcNA() {
        return this.mTWLV;
    }

    public final void jdF33N(boolean z10) {
        this.oyaOvpOs = z10;
    }

    public final void mK94T(Integer num) {
        this.eszJ2B0a = num;
    }

    public final String mTWLV() {
        return this.rJCQt16;
    }

    public final void myMyVU(List list) {
        this.jAM6dcNA = list;
    }

    public final Boolean n84TFkA9() {
        return this.qLLw0g;
    }

    public final void nyeBEo(String str) {
        this.eLbhX59K = str;
    }

    public final String oZ7qYn() {
        return this.eLbhX59K;
    }

    public final Integer osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final String oyaOvpOs() {
        return this.yxejkub;
    }

    public final Object q1ORKN() {
        return this.oZ7qYn;
    }

    public final String qLLw0g() {
        return this.rjljd6i;
    }

    public final Integer rJCQt16() {
        return this.osx7Pl0E;
    }

    public final String rjljd6i() {
        return this.aXYSYCVY;
    }

    public final List rtsRj() {
        return this.jAM6dcNA;
    }

    public final void sMxPLer(String str) {
        this.ivfTYNl = str;
    }

    public final void sgXstV(String str) {
        this.yxejkub = str;
    }

    public String toString() {
        return "UTHLocal(defaultLogoId=" + this.eszJ2B0a + ", narrationName=" + this.aXYSYCVY + ", narrationContentDescription=" + this.eLbhX59K + ", formattedAmount=" + this.zDWsfFRp + ", amountContentDescription=" + this.ivfTYNl + ", txnAmountColour=" + this.osx7Pl0E + ", datetimeLocaleText=" + this.dUI84 + ", secondPartyLogoUrl=" + this.oZ7qYn + ", secondPartyLogoText=" + this.rjljd6i + ", secondPartyLogoColor=" + this.zPJpxWz + ", isAspectRatioMatched=" + this.qLLw0g + ", statusTextColor=" + this.q1ORKN + ", statusImageResId=" + this.uTIfLNK0 + ", backgroundDrawable=" + this.uYRSwDm + ", userInstrumentText=" + this.yxejkub + ", userInstrumentContentDesc=" + this.mTWLV + ", transactionContentDescription=" + this.rJCQt16 + ", userInstrumentLogos=" + this.jAM6dcNA + ", isShowGoOnlineBadge=" + this.rtsRj + ", isPPSEvent=" + this.oyaOvpOs + ", status=" + this.n84TFkA9 + ")";
    }

    public final Integer uTIfLNK0() {
        return this.n84TFkA9;
    }

    public final Integer uYRSwDm() {
        return this.uTIfLNK0;
    }

    public final void wtGiK9b(String str) {
        this.aXYSYCVY = str;
    }

    public final Integer yxejkub() {
        return this.q1ORKN;
    }

    public final void z3luKc(Integer num) {
        this.uTIfLNK0 = num;
    }

    public final Integer zDWsfFRp() {
        return this.uYRSwDm;
    }

    public final LNd998w zPJpxWz() {
        return this.zPJpxWz;
    }

    public /* synthetic */ Jg4Z0Io9(Integer num, String str, String str2, String str3, String str4, Integer num2, String str5, Object obj, String str6, LNd998w lNd998w, Boolean bool, Integer num3, Integer num4, Integer num5, String str7, String str8, String str9, List list, boolean z10, boolean z11, Integer num6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : num2, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : obj, (i10 & 256) != 0 ? null : str6, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : lNd998w, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? Boolean.TRUE : bool, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : num3, (i10 & 4096) != 0 ? null : num4, (i10 & 8192) != 0 ? null : num5, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str7, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str8, (i10 & 65536) != 0 ? null : str9, (i10 & 131072) != 0 ? null : list, (i10 & 262144) != 0 ? false : z10, (i10 & 524288) == 0 ? z11 : false, (i10 & 1048576) != 0 ? null : num6);
    }
}
