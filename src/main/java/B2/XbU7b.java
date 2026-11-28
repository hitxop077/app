package B2;

import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.data.models.messages.MessagePaymentStatus;
import com.paytm.android.chat.data.models.messages.SplitStatus;
import com.paytm.network.utils.RedirectTrail;
import java.util.Locale;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b extends LNd998w implements Comparable {
    public static final MY3jR c7YX1WU9 = new MY3jR(null);
    public static final int unpHX = 8;
    public final boolean aunfN;
    public boolean bBHqyf;
    public boolean cOkM2;
    public boolean ca3iT;
    public final boolean dNE3s;
    public final String fdmP9GD;
    public final String gmzPK;
    public boolean gzG2nSGx;
    public boolean i2VlO;
    public final boolean kEFka3;
    public boolean lw3QOa;
    public final boolean lxTJQA;
    public final com.paytm.android.chat.viewmodels.RFQ3AA8 nhkrxQ;
    public final String njNibPNp;
    public final SplitStatus pz7TsV;
    public final String qLTwSRg;
    public final MessagePaymentStatus sRtu3PUY;
    public final String vo5p9AUA;
    public double vskcqLTQ;
    public final String xINpNt2d;
    public boolean xnFvJEz;
    public boolean ytgMq;
    public final String zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ XbU7b(String str, String str2, String str3, String str4, String str5, String str6, double d10, SplitStatus splitStatus, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, MessagePaymentStatus messagePaymentStatus, boolean z17, boolean z18, String str7, boolean z19, com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, str3, str4, str5, (i10 & 32) != 0 ? "" : str6, (i10 & 64) != 0 ? 0.0d : d10, (i10 & 128) != 0 ? SplitStatus.PENDING : splitStatus, (i10 & 256) != 0 ? true : z10, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? true : z11, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z12, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z13, (i10 & 4096) != 0 ? false : z14, (i10 & 8192) != 0 ? false : z15, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z16, (32768 & i10) != 0 ? MessagePaymentStatus.IDLE : messagePaymentStatus, (65536 & i10) != 0 ? false : z17, (131072 & i10) != 0 ? true : z18, (262144 & i10) != 0 ? null : str7, z19, (i10 & 1048576) != 0 ? com.paytm.android.chat.viewmodels.RFQ3AA8.Member : rfq3aa8);
    }

    public static /* synthetic */ XbU7b dUI84(XbU7b xbU7b, String str, String str2, String str3, String str4, String str5, String str6, double d10, SplitStatus splitStatus, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, MessagePaymentStatus messagePaymentStatus, boolean z17, boolean z18, String str7, boolean z19, com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa8, int i10, Object obj) {
        com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa9;
        boolean z20;
        String str8 = (i10 & 1) != 0 ? xbU7b.njNibPNp : str;
        String str9 = (i10 & 2) != 0 ? xbU7b.vo5p9AUA : str2;
        String str10 = (i10 & 4) != 0 ? xbU7b.gmzPK : str3;
        String str11 = (i10 & 8) != 0 ? xbU7b.zYD7SXW6 : str4;
        String str12 = (i10 & 16) != 0 ? xbU7b.xINpNt2d : str5;
        String str13 = (i10 & 32) != 0 ? xbU7b.fdmP9GD : str6;
        double d11 = (i10 & 64) != 0 ? xbU7b.vskcqLTQ : d10;
        SplitStatus splitStatus2 = (i10 & 128) != 0 ? xbU7b.pz7TsV : splitStatus;
        boolean z21 = (i10 & 256) != 0 ? xbU7b.dNE3s : z10;
        boolean z22 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? xbU7b.i2VlO : z11;
        boolean z23 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? xbU7b.zigsCJW : z12;
        boolean z24 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? xbU7b.ca3iT : z13;
        boolean z25 = (i10 & 4096) != 0 ? xbU7b.bBHqyf : z14;
        String str14 = str8;
        boolean z26 = (i10 & 8192) != 0 ? xbU7b.xnFvJEz : z15;
        boolean z27 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? xbU7b.cOkM2 : z16;
        MessagePaymentStatus messagePaymentStatus2 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? xbU7b.sRtu3PUY : messagePaymentStatus;
        boolean z28 = (i10 & 65536) != 0 ? xbU7b.ytgMq : z17;
        boolean z29 = (i10 & 131072) != 0 ? xbU7b.lw3QOa : z18;
        String str15 = (i10 & 262144) != 0 ? xbU7b.qLTwSRg : str7;
        boolean z30 = (i10 & 524288) != 0 ? xbU7b.kEFka3 : z19;
        if ((i10 & 1048576) != 0) {
            z20 = z30;
            rfq3aa9 = xbU7b.nhkrxQ;
        } else {
            rfq3aa9 = rfq3aa8;
            z20 = z30;
        }
        return xbU7b.osx7Pl0E(str14, str9, str10, str11, str12, str13, d11, splitStatus2, z21, z22, z23, z24, z25, z26, z27, messagePaymentStatus2, z28, z29, str15, z20, rfq3aa9);
    }

    public final boolean bsO5Vo() {
        return this.zigsCJW;
    }

    public final boolean c1pvtY() {
        return this.ca3iT;
    }

    public final void ceTXybVl(double d10) {
        this.vskcqLTQ = d10;
    }

    public final boolean eImdmIyv() {
        return this.i2VlO;
    }

    public final boolean eTQUrp() {
        return this.xnFvJEz;
    }

    public final void egsKh(boolean z10) {
        this.cOkM2 = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.njNibPNp, xbU7b.njNibPNp) && Intrinsics.areEqual(this.vo5p9AUA, xbU7b.vo5p9AUA) && Intrinsics.areEqual(this.gmzPK, xbU7b.gmzPK) && Intrinsics.areEqual(this.zYD7SXW6, xbU7b.zYD7SXW6) && Intrinsics.areEqual(this.xINpNt2d, xbU7b.xINpNt2d) && Intrinsics.areEqual(this.fdmP9GD, xbU7b.fdmP9GD) && Double.compare(this.vskcqLTQ, xbU7b.vskcqLTQ) == 0 && this.pz7TsV == xbU7b.pz7TsV && this.dNE3s == xbU7b.dNE3s && this.i2VlO == xbU7b.i2VlO && this.zigsCJW == xbU7b.zigsCJW && this.ca3iT == xbU7b.ca3iT && this.bBHqyf == xbU7b.bBHqyf && this.xnFvJEz == xbU7b.xnFvJEz && this.cOkM2 == xbU7b.cOkM2 && this.sRtu3PUY == xbU7b.sRtu3PUY && this.ytgMq == xbU7b.ytgMq && this.lw3QOa == xbU7b.lw3QOa && Intrinsics.areEqual(this.qLTwSRg, xbU7b.qLTwSRg) && this.kEFka3 == xbU7b.kEFka3 && this.nhkrxQ == xbU7b.nhkrxQ;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compareTo(XbU7b other) {
        Intrinsics.checkNotNullParameter(other, "other");
        com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa8 = other.nhkrxQ;
        com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa9 = com.paytm.android.chat.viewmodels.RFQ3AA8.SuperAdmin;
        boolean z10 = rfq3aa8 == rfq3aa9;
        com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa10 = this.nhkrxQ;
        boolean z11 = rfq3aa10 == rfq3aa9;
        com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa11 = com.paytm.android.chat.viewmodels.RFQ3AA8.Admin;
        boolean z12 = rfq3aa8 == rfq3aa11;
        boolean z13 = rfq3aa10 == rfq3aa11;
        boolean z14 = this.xnFvJEz;
        if (!z14 && other.xnFvJEz) {
            return 1;
        }
        if (z14 && !other.xnFvJEz) {
            return -1;
        }
        if (!z11 && z10) {
            return 1;
        }
        if (z11 && !z10) {
            return -1;
        }
        if (!z13 && z12) {
            return 1;
        }
        if (z13 && !z12) {
            return -1;
        }
        boolean z15 = this.bBHqyf;
        if (!z15 && other.bBHqyf) {
            return 1;
        }
        if (z15 && !other.bBHqyf) {
            return -1;
        }
        boolean z16 = this.gzG2nSGx;
        if (!z16 && other.gzG2nSGx) {
            return 1;
        }
        if (z16 && !other.gzG2nSGx) {
            return -1;
        }
        boolean zMTWLV = Bv3FS.mTWLV(this.gmzPK);
        boolean zMTWLV2 = Bv3FS.mTWLV(other.gmzPK);
        if (zMTWLV && !zMTWLV2) {
            return 1;
        }
        if (!zMTWLV && zMTWLV2) {
            return -1;
        }
        String str = this.gmzPK;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String lowerCase2 = other.gmzPK.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return lowerCase.compareTo(lowerCase2);
    }

    public final void fk0tr(boolean z10) {
        this.zigsCJW = z10;
    }

    public final void gA0EO(boolean z10) {
        this.lw3QOa = z10;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((this.njNibPNp.hashCode() * 31) + this.vo5p9AUA.hashCode()) * 31) + this.gmzPK.hashCode()) * 31) + this.zYD7SXW6.hashCode()) * 31) + this.xINpNt2d.hashCode()) * 31) + this.fdmP9GD.hashCode()) * 31) + Double.hashCode(this.vskcqLTQ)) * 31) + this.pz7TsV.hashCode()) * 31) + Boolean.hashCode(this.dNE3s)) * 31) + Boolean.hashCode(this.i2VlO)) * 31) + Boolean.hashCode(this.zigsCJW)) * 31) + Boolean.hashCode(this.ca3iT)) * 31) + Boolean.hashCode(this.bBHqyf)) * 31) + Boolean.hashCode(this.xnFvJEz)) * 31) + Boolean.hashCode(this.cOkM2)) * 31) + this.sRtu3PUY.hashCode()) * 31) + Boolean.hashCode(this.ytgMq)) * 31) + Boolean.hashCode(this.lw3QOa)) * 31;
        String str = this.qLTwSRg;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.kEFka3)) * 31) + this.nhkrxQ.hashCode();
    }

    public final double jAM6dcNA() {
        return this.vskcqLTQ;
    }

    public final boolean jdF33N() {
        return this.kEFka3;
    }

    public final boolean mK94T() {
        return this.ytgMq;
    }

    public final boolean n84TFkA9() {
        return this.lw3QOa;
    }

    public final boolean nyeBEo() {
        return this.gzG2nSGx;
    }

    public final String oZ7qYn() {
        return this.xINpNt2d;
    }

    public final XbU7b osx7Pl0E(String uniqueId, String memberId, String memberName, String phoneNumber, String displayPhoneNumber, String photoUri, double d10, SplitStatus status, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, MessagePaymentStatus paymentStatus, boolean z17, boolean z18, String str, boolean z19, com.paytm.android.chat.viewmodels.RFQ3AA8 memberType) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        Intrinsics.checkNotNullParameter(memberName, "memberName");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(displayPhoneNumber, "displayPhoneNumber");
        Intrinsics.checkNotNullParameter(photoUri, "photoUri");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(paymentStatus, "paymentStatus");
        Intrinsics.checkNotNullParameter(memberType, "memberType");
        return new XbU7b(uniqueId, memberId, memberName, phoneNumber, displayPhoneNumber, photoUri, d10, status, z10, z11, z12, z13, z14, z15, z16, paymentStatus, z17, z18, str, z19, memberType);
    }

    public final boolean oyaOvpOs() {
        return this.bBHqyf;
    }

    public final com.paytm.android.chat.viewmodels.RFQ3AA8 q1ORKN() {
        return this.nhkrxQ;
    }

    public final String qLLw0g() {
        return this.gmzPK;
    }

    public final String rJCQt16() {
        return this.qLTwSRg;
    }

    public final boolean rjljd6i() {
        return this.dNE3s;
    }

    public final String rtsRj() {
        return this.njNibPNp;
    }

    public final MessagePaymentStatus uTIfLNK0() {
        return this.sRtu3PUY;
    }

    public final String uYRSwDm() {
        return this.zYD7SXW6;
    }

    public final boolean wtGiK9b() {
        return this.cOkM2;
    }

    public final String yxejkub() {
        return this.fdmP9GD;
    }

    public final void z3luKc(boolean z10) {
        this.i2VlO = z10;
    }

    public final String zPJpxWz() {
        return this.vo5p9AUA;
    }

    public String toString() {
        return "SplitModel(uniqueId=" + this.njNibPNp + RMYshdd.TENJdOxdhPoHMf + this.vo5p9AUA + ", memberName=" + this.gmzPK + ", phoneNumber=" + this.zYD7SXW6 + ", displayPhoneNumber=" + this.xINpNt2d + ", photoUri=" + this.fdmP9GD + ", splitAmount=" + this.vskcqLTQ + ", status=" + this.pz7TsV + ", exist=" + this.dNE3s + ", isFocusable=" + this.i2VlO + ", isEdited=" + this.zigsCJW + ", isError=" + this.ca3iT + ", isCreator=" + this.bBHqyf + ", isMe=" + this.xnFvJEz + ", isSelected=" + this.cOkM2 + ", paymentStatus=" + this.sRtu3PUY + ", isFromContact=" + this.ytgMq + ", isDividerVisible=" + this.lw3QOa + ", sendbirdName=" + this.qLTwSRg + ", isUserDeactivated=" + this.kEFka3 + ", memberType=" + this.nhkrxQ + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(String uniqueId, String memberId, String memberName, String phoneNumber, String displayPhoneNumber, String photoUri, double d10, SplitStatus status, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, MessagePaymentStatus paymentStatus, boolean z17, boolean z18, String str, boolean z19, com.paytm.android.chat.viewmodels.RFQ3AA8 memberType) {
        super(null);
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        Intrinsics.checkNotNullParameter(memberName, "memberName");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(displayPhoneNumber, "displayPhoneNumber");
        Intrinsics.checkNotNullParameter(photoUri, "photoUri");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(paymentStatus, "paymentStatus");
        Intrinsics.checkNotNullParameter(memberType, "memberType");
        this.njNibPNp = uniqueId;
        this.vo5p9AUA = memberId;
        this.gmzPK = memberName;
        this.zYD7SXW6 = phoneNumber;
        this.xINpNt2d = displayPhoneNumber;
        this.fdmP9GD = photoUri;
        this.vskcqLTQ = d10;
        this.pz7TsV = status;
        this.dNE3s = z10;
        this.i2VlO = z11;
        this.zigsCJW = z12;
        this.ca3iT = z13;
        this.bBHqyf = z14;
        this.xnFvJEz = z15;
        this.cOkM2 = z16;
        this.sRtu3PUY = paymentStatus;
        this.ytgMq = z17;
        this.lw3QOa = z18;
        this.qLTwSRg = str;
        this.kEFka3 = z19;
        this.nhkrxQ = memberType;
        this.gzG2nSGx = status == SplitStatus.PAID;
        this.aunfN = status == SplitStatus.PARTIAL_PAID;
        this.lxTJQA = status == SplitStatus.PENDING;
    }
}
