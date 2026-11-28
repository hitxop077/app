package p674w4;

import com.paytm.android.pd.tomobilenew.reminders.XbU7b;
import com.paytm.network.utils.RedirectTrail;
import java.util.Date;
import kotlin.Pair;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;
import p554s4.U080F;
import p760z3.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public final String dUI84;
    public final MY3jR eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String jAM6dcNA;
    public final Long mTWLV;
    public final String oZ7qYn;
    public final AAnYcst osx7Pl0E;
    public final Double q1ORKN;
    public final Long qLLw0g;
    public final String rJCQt16;
    public final boolean rjljd6i;
    public final Pair rtsRj;
    public final Integer uTIfLNK0;
    public final Long uYRSwDm;
    public final Date yxejkub;
    public final Double zDWsfFRp;
    public final RFQ3AA8 zPJpxWz;

    public LNd998w(String recPayId, String name, MY3jR avatarData, Double d10, String str, AAnYcst aAnYcst, String viewHistoryDeeplink, String payDeeplink, boolean z10, RFQ3AA8 rfq3aa8, Long l10, Double d11, Integer num, Long l11, Date date, Long l12, String str2, String str3) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(recPayId, "recPayId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(avatarData, "avatarData");
        Intrinsics.checkNotNullParameter(viewHistoryDeeplink, "viewHistoryDeeplink");
        Intrinsics.checkNotNullParameter(payDeeplink, "payDeeplink");
        this.eszJ2B0a = recPayId;
        this.aXYSYCVY = name;
        this.eLbhX59K = avatarData;
        this.zDWsfFRp = d10;
        this.ivfTYNl = str;
        this.osx7Pl0E = aAnYcst;
        this.dUI84 = viewHistoryDeeplink;
        this.oZ7qYn = payDeeplink;
        this.rjljd6i = z10;
        this.zPJpxWz = rfq3aa8;
        this.qLLw0g = l10;
        this.q1ORKN = d11;
        this.uTIfLNK0 = num;
        this.uYRSwDm = l11;
        this.yxejkub = date;
        this.mTWLV = l12;
        this.rJCQt16 = str2;
        this.jAM6dcNA = str3;
        Pair pair = null;
        if (l10 == null || d11 == null || l11 == null) {
            if (l10 != null && d11 != null) {
                String strZPJpxWz = zPJpxWz();
                String strQLLw0g = qLLw0g();
                if (strZPJpxWz != null && strQLLw0g != null) {
                    pair = new Pair(Integer.valueOf(VI3TfJlk.pd_reminder_opted_last_transaction), new String[]{strZPJpxWz, strQLLw0g});
                }
            } else if (l11 != null && (strRjljd6i = XbU7b.eszJ2B0a.rjljd6i(l11, "dd MMM yyyy")) != null) {
                pair = new Pair(Integer.valueOf(VI3TfJlk.pd_reminder_marked_as_paid_on_date), new String[]{strRjljd6i});
            }
        } else if (l11.longValue() > l10.longValue()) {
            String strRjljd6i2 = XbU7b.eszJ2B0a.rjljd6i(l11, "dd MMM yy");
            if (strRjljd6i2 != null) {
                pair = new Pair(Integer.valueOf(VI3TfJlk.pd_reminder_marked_as_paid_on_date), new String[]{strRjljd6i2});
            }
        } else {
            String strZPJpxWz2 = zPJpxWz();
            String strQLLw0g2 = qLLw0g();
            if (strZPJpxWz2 != null && strQLLw0g2 != null) {
                pair = new Pair(Integer.valueOf(VI3TfJlk.pd_reminder_opted_last_transaction), new String[]{strZPJpxWz2, strQLLw0g2});
            }
        }
        this.rtsRj = pair;
    }

    public static /* synthetic */ LNd998w aXYSYCVY(LNd998w lNd998w, String str, String str2, MY3jR mY3jR, Double d10, String str3, AAnYcst aAnYcst, String str4, String str5, boolean z10, RFQ3AA8 rfq3aa8, Long l10, Double d11, Integer num, Long l11, Date date, Long l12, String str6, String str7, int i10, Object obj) {
        String str8;
        String str9;
        String str10 = (i10 & 1) != 0 ? lNd998w.eszJ2B0a : str;
        String str11 = (i10 & 2) != 0 ? lNd998w.aXYSYCVY : str2;
        MY3jR mY3jR2 = (i10 & 4) != 0 ? lNd998w.eLbhX59K : mY3jR;
        Double d12 = (i10 & 8) != 0 ? lNd998w.zDWsfFRp : d10;
        String str12 = (i10 & 16) != 0 ? lNd998w.ivfTYNl : str3;
        AAnYcst aAnYcst2 = (i10 & 32) != 0 ? lNd998w.osx7Pl0E : aAnYcst;
        String str13 = (i10 & 64) != 0 ? lNd998w.dUI84 : str4;
        String str14 = (i10 & 128) != 0 ? lNd998w.oZ7qYn : str5;
        boolean z11 = (i10 & 256) != 0 ? lNd998w.rjljd6i : z10;
        RFQ3AA8 rfq3aa9 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? lNd998w.zPJpxWz : rfq3aa8;
        Long l13 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? lNd998w.qLLw0g : l10;
        Double d13 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? lNd998w.q1ORKN : d11;
        Integer num2 = (i10 & 4096) != 0 ? lNd998w.uTIfLNK0 : num;
        Long l14 = (i10 & 8192) != 0 ? lNd998w.uYRSwDm : l11;
        String str15 = str10;
        Date date2 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? lNd998w.yxejkub : date;
        Long l15 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? lNd998w.mTWLV : l12;
        String str16 = (i10 & 65536) != 0 ? lNd998w.rJCQt16 : str6;
        if ((i10 & 131072) != 0) {
            str9 = str16;
            str8 = lNd998w.jAM6dcNA;
        } else {
            str8 = str7;
            str9 = str16;
        }
        return lNd998w.eszJ2B0a(str15, str11, mY3jR2, d12, str12, aAnYcst2, str13, str14, z11, rfq3aa9, l13, d13, num2, l14, date2, l15, str9, str8);
    }

    public final Date dUI84() {
        return this.yxejkub;
    }

    public final RFQ3AA8 eLbhX59K() {
        return this.zPJpxWz;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && Intrinsics.areEqual((Object) this.zDWsfFRp, (Object) lNd998w.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lNd998w.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, lNd998w.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, lNd998w.dUI84) && Intrinsics.areEqual(this.oZ7qYn, lNd998w.oZ7qYn) && this.rjljd6i == lNd998w.rjljd6i && this.zPJpxWz == lNd998w.zPJpxWz && Intrinsics.areEqual(this.qLLw0g, lNd998w.qLLw0g) && Intrinsics.areEqual((Object) this.q1ORKN, (Object) lNd998w.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, lNd998w.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, lNd998w.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, lNd998w.yxejkub) && Intrinsics.areEqual(this.mTWLV, lNd998w.mTWLV) && Intrinsics.areEqual(this.rJCQt16, lNd998w.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, lNd998w.jAM6dcNA);
    }

    public final LNd998w eszJ2B0a(String recPayId, String name, MY3jR avatarData, Double d10, String str, AAnYcst aAnYcst, String viewHistoryDeeplink, String payDeeplink, boolean z10, RFQ3AA8 rfq3aa8, Long l10, Double d11, Integer num, Long l11, Date date, Long l12, String str2, String str3) {
        Intrinsics.checkNotNullParameter(recPayId, "recPayId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(avatarData, "avatarData");
        Intrinsics.checkNotNullParameter(viewHistoryDeeplink, "viewHistoryDeeplink");
        Intrinsics.checkNotNullParameter(payDeeplink, "payDeeplink");
        return new LNd998w(recPayId, name, avatarData, d10, str, aAnYcst, viewHistoryDeeplink, payDeeplink, z10, rfq3aa8, l10, d11, num, l11, date, l12, str2, str3);
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
        Double d10 = this.zDWsfFRp;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str = this.ivfTYNl;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        AAnYcst aAnYcst = this.osx7Pl0E;
        int iHashCode4 = (((((((iHashCode3 + (aAnYcst == null ? 0 : aAnYcst.hashCode())) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31) + Boolean.hashCode(this.rjljd6i)) * 31;
        RFQ3AA8 rfq3aa8 = this.zPJpxWz;
        int iHashCode5 = (iHashCode4 + (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 31;
        Long l10 = this.qLLw0g;
        int iHashCode6 = (iHashCode5 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Double d11 = this.q1ORKN;
        int iHashCode7 = (iHashCode6 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Integer num = this.uTIfLNK0;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Long l11 = this.uYRSwDm;
        int iHashCode9 = (iHashCode8 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Date date = this.yxejkub;
        int iHashCode10 = (iHashCode9 + (date == null ? 0 : date.hashCode())) * 31;
        Long l12 = this.mTWLV;
        int iHashCode11 = (iHashCode10 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str2 = this.rJCQt16;
        int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.jAM6dcNA;
        return iHashCode12 + (str3 != null ? str3.hashCode() : 0);
    }

    public final Long ivfTYNl() {
        return this.mTWLV;
    }

    public final String jAM6dcNA() {
        U080F u080fMTWLV = mTWLV();
        if (u080fMTWLV != null) {
            return u080fMTWLV.getType();
        }
        return null;
    }

    public final U080F mTWLV() {
        AAnYcst aAnYcst = this.osx7Pl0E;
        if (aAnYcst != null) {
            String strZDWsfFRp = aAnYcst.zDWsfFRp();
            String strAXYSYCVY = this.osx7Pl0E.aXYSYCVY();
            String strEszJ2B0a = this.osx7Pl0E.eszJ2B0a();
            String strIvfTYNl = this.osx7Pl0E.ivfTYNl();
            String strELbhX59K = this.osx7Pl0E.eLbhX59K();
            if (strZDWsfFRp != null) {
                return U080F.CustId;
            }
            if (strAXYSYCVY != null) {
                return U080F.Mid;
            }
            if (strEszJ2B0a != null) {
                return U080F.AccRefId;
            }
            if (strIvfTYNl != null) {
                return U080F.Vpa;
            }
            if (strELbhX59K != null) {
                return U080F.Mobile;
            }
        }
        return null;
    }

    public final String oZ7qYn() {
        if (this.yxejkub == null) {
            return null;
        }
        return p554s4.SFMiYa.eszJ2B0a().format(this.yxejkub);
    }

    public final String osx7Pl0E() {
        return N1vNRFSd.aXYSYCVY(this.zDWsfFRp, null, 2, null);
    }

    public final String oyaOvpOs() {
        return this.rJCQt16;
    }

    public final String q1ORKN() {
        return this.aXYSYCVY;
    }

    public final String qLLw0g() {
        return XbU7b.eszJ2B0a.rjljd6i(this.qLLw0g, "dd MMM yy");
    }

    public final String rJCQt16() {
        return this.ivfTYNl;
    }

    public final Pair rjljd6i() {
        return this.rtsRj;
    }

    public final String rtsRj() {
        return this.dUI84;
    }

    public String toString() {
        return "ReminderData(recPayId=" + this.eszJ2B0a + ", name=" + this.aXYSYCVY + ", avatarData=" + this.eLbhX59K + ", amount=" + this.zDWsfFRp + ", tag=" + this.ivfTYNl + ", identifiers=" + this.osx7Pl0E + ", viewHistoryDeeplink=" + this.dUI84 + ", payDeeplink=" + this.oZ7qYn + ", loadingForMarkAsPaid=" + this.rjljd6i + ", animationState=" + this.zPJpxWz + ", lastTransactionTimeInMillis=" + this.qLLw0g + ", lastTransactionAmount=" + this.q1ORKN + ", lastPaymentResId=" + this.uTIfLNK0 + ", markPaidAtInMillis=" + this.uYRSwDm + ", dueDate=" + this.yxejkub + ", createdOn=" + this.mTWLV + ", viewHistoryText=" + this.rJCQt16 + ", payNowText=" + this.jAM6dcNA + ")";
    }

    public final String uTIfLNK0() {
        return this.oZ7qYn;
    }

    public final String uYRSwDm() {
        return this.jAM6dcNA;
    }

    public final String yxejkub() {
        return this.eszJ2B0a;
    }

    public final MY3jR zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final String zPJpxWz() {
        return N1vNRFSd.aXYSYCVY(this.q1ORKN, null, 2, null);
    }

    public /* synthetic */ LNd998w(String str, String str2, MY3jR mY3jR, Double d10, String str3, AAnYcst aAnYcst, String str4, String str5, boolean z10, RFQ3AA8 rfq3aa8, Long l10, Double d11, Integer num, Long l11, Date date, Long l12, String str6, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? new MY3jR(null, null, null, 7, null) : mY3jR, d10, str3, aAnYcst, (i10 & 64) != 0 ? "" : str4, (i10 & 128) != 0 ? "" : str5, (i10 & 256) != 0 ? false : z10, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : rfq3aa8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : l10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : d11, (i10 & 4096) != 0 ? null : num, (i10 & 8192) != 0 ? null : l11, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : date, (32768 & i10) != 0 ? null : l12, (65536 & i10) != 0 ? null : str6, (i10 & 131072) != 0 ? null : str7);
    }
}
