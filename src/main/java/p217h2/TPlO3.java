package p217h2;

import G2.VI3TfJlk;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.bean.RegistrationStatus;
import com.paytm.android.chat.bean.UserType;
import com.paytm.android.chat.viewmodels.RFQ3AA8;
import com.paytm.network.utils.RedirectTrail;
import java.util.Locale;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class TPlO3 implements Comparable {
    public boolean aunfN;
    public final RegistrationStatus bBHqyf;
    public final boolean c7YX1WU9;
    public final String cOkM2;
    public final boolean ca3iT;
    public final boolean dNE3s;
    public final Boolean egwiL;
    public final String fdmP9GD;
    public final RFQ3AA8 gmzPK;
    public boolean gzG2nSGx;
    public final String hPPIn;
    public final String i2VlO;
    public final ChatPayeeUser jac3rpKK;
    public boolean kEFka3;
    public final String lw3QOa;
    public String lxTJQA;
    public final boolean nhkrxQ;
    public final String njNibPNp;
    public final String pz7TsV;
    public final String qLTwSRg;
    public final VI3TfJlk sRtu3PUY;
    public RFQ3AA8 tEbMphw;
    public final String unpHX;
    public final boolean vo5p9AUA;
    public final String vskcqLTQ;
    public final String vzUOf;
    public final UserType xINpNt2d;
    public String xnFvJEz;
    public final String ytgMq;
    public String zYD7SXW6;
    public final boolean zigsCJW;
    public static final MY3jR tsE7SX = new MY3jR(null);
    public static final int rNBr2J6 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public TPlO3(String str, boolean z10, RFQ3AA8 rfq3aa8, String str2, UserType userType, String str3, String str4, String str5, boolean z11, String str6, boolean z12, boolean z13, RegistrationStatus registrationStatus, String str7, String str8, VI3TfJlk vI3TfJlk, String str9, String str10, String str11, boolean z14, boolean z15, boolean z16, boolean z17, String str12, boolean z18, String str13, ChatPayeeUser chatPayeeUser, Boolean bool, String str14, RFQ3AA8 groupUserType, String str15) {
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(groupUserType, "groupUserType");
        this.njNibPNp = str;
        this.vo5p9AUA = z10;
        this.gmzPK = rfq3aa8;
        this.zYD7SXW6 = str2;
        this.xINpNt2d = userType;
        this.fdmP9GD = str3;
        this.vskcqLTQ = str4;
        this.pz7TsV = str5;
        this.dNE3s = z11;
        this.i2VlO = str6;
        this.zigsCJW = z12;
        this.ca3iT = z13;
        this.bBHqyf = registrationStatus;
        this.xnFvJEz = str7;
        this.cOkM2 = str8;
        this.sRtu3PUY = vI3TfJlk;
        this.ytgMq = str9;
        this.lw3QOa = str10;
        this.qLTwSRg = str11;
        this.kEFka3 = z14;
        this.nhkrxQ = z15;
        this.gzG2nSGx = z16;
        this.aunfN = z17;
        this.lxTJQA = str12;
        this.c7YX1WU9 = z18;
        this.unpHX = str13;
        this.jac3rpKK = chatPayeeUser;
        this.egwiL = bool;
        this.hPPIn = str14;
        this.tEbMphw = groupUserType;
        this.vzUOf = str15;
    }

    public static /* synthetic */ TPlO3 dUI84(TPlO3 tPlO3, String str, boolean z10, RFQ3AA8 rfq3aa8, String str2, UserType userType, String str3, String str4, String str5, boolean z11, String str6, boolean z12, boolean z13, RegistrationStatus registrationStatus, String str7, String str8, VI3TfJlk vI3TfJlk, String str9, String str10, String str11, boolean z14, boolean z15, boolean z16, boolean z17, String str12, boolean z18, String str13, ChatPayeeUser chatPayeeUser, Boolean bool, String str14, RFQ3AA8 rfq3aa9, String str15, int i10, Object obj) {
        String str16;
        RFQ3AA8 rfq3aa10;
        String str17 = (i10 & 1) != 0 ? tPlO3.njNibPNp : str;
        boolean z19 = (i10 & 2) != 0 ? tPlO3.vo5p9AUA : z10;
        RFQ3AA8 rfq3aa11 = (i10 & 4) != 0 ? tPlO3.gmzPK : rfq3aa8;
        String str18 = (i10 & 8) != 0 ? tPlO3.zYD7SXW6 : str2;
        UserType userType2 = (i10 & 16) != 0 ? tPlO3.xINpNt2d : userType;
        String str19 = (i10 & 32) != 0 ? tPlO3.fdmP9GD : str3;
        String str20 = (i10 & 64) != 0 ? tPlO3.vskcqLTQ : str4;
        String str21 = (i10 & 128) != 0 ? tPlO3.pz7TsV : str5;
        boolean z20 = (i10 & 256) != 0 ? tPlO3.dNE3s : z11;
        String str22 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? tPlO3.i2VlO : str6;
        boolean z21 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? tPlO3.zigsCJW : z12;
        boolean z22 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? tPlO3.ca3iT : z13;
        RegistrationStatus registrationStatus2 = (i10 & 4096) != 0 ? tPlO3.bBHqyf : registrationStatus;
        String str23 = (i10 & 8192) != 0 ? tPlO3.xnFvJEz : str7;
        String str24 = str17;
        String str25 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? tPlO3.cOkM2 : str8;
        VI3TfJlk vI3TfJlk2 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? tPlO3.sRtu3PUY : vI3TfJlk;
        String str26 = (i10 & 65536) != 0 ? tPlO3.ytgMq : str9;
        String str27 = (i10 & 131072) != 0 ? tPlO3.lw3QOa : str10;
        String str28 = (i10 & 262144) != 0 ? tPlO3.qLTwSRg : str11;
        boolean z23 = (i10 & 524288) != 0 ? tPlO3.kEFka3 : z14;
        boolean z24 = (i10 & 1048576) != 0 ? tPlO3.nhkrxQ : z15;
        boolean z25 = (i10 & 2097152) != 0 ? tPlO3.gzG2nSGx : z16;
        boolean z26 = (i10 & 4194304) != 0 ? tPlO3.aunfN : z17;
        String str29 = (i10 & 8388608) != 0 ? tPlO3.lxTJQA : str12;
        boolean z27 = (i10 & 16777216) != 0 ? tPlO3.c7YX1WU9 : z18;
        String str30 = (i10 & 33554432) != 0 ? tPlO3.unpHX : str13;
        ChatPayeeUser chatPayeeUser2 = (i10 & 67108864) != 0 ? tPlO3.jac3rpKK : chatPayeeUser;
        Boolean bool2 = (i10 & 134217728) != 0 ? tPlO3.egwiL : bool;
        String str31 = (i10 & 268435456) != 0 ? tPlO3.hPPIn : str14;
        RFQ3AA8 rfq3aa12 = (i10 & 536870912) != 0 ? tPlO3.tEbMphw : rfq3aa9;
        if ((i10 & 1073741824) != 0) {
            rfq3aa10 = rfq3aa12;
            str16 = tPlO3.vzUOf;
        } else {
            str16 = str15;
            rfq3aa10 = rfq3aa12;
        }
        return tPlO3.osx7Pl0E(str24, z19, rfq3aa11, str18, userType2, str19, str20, str21, z20, str22, z21, z22, registrationStatus2, str23, str25, vI3TfJlk2, str26, str27, str28, z23, z24, z25, z26, str29, z27, str30, chatPayeeUser2, bool2, str31, rfq3aa10, str16);
    }

    public final void aNB31q(RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<set-?>");
        this.tEbMphw = rfq3aa8;
    }

    public final String bsO5Vo() {
        return this.zYD7SXW6;
    }

    public final String c1pvtY() {
        return this.lw3QOa;
    }

    public final boolean ceTXybVl() {
        return this.nhkrxQ;
    }

    public final boolean d3penA() {
        return this.aunfN;
    }

    public final String eImdmIyv() {
        return this.cOkM2;
    }

    public final boolean eTQUrp() {
        return this.ca3iT;
    }

    public final boolean egsKh() {
        return this.kEFka3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TPlO3)) {
            return false;
        }
        TPlO3 tPlO3 = (TPlO3) obj;
        return Intrinsics.areEqual(this.njNibPNp, tPlO3.njNibPNp) && this.vo5p9AUA == tPlO3.vo5p9AUA && Intrinsics.areEqual(this.gmzPK, tPlO3.gmzPK) && Intrinsics.areEqual(this.zYD7SXW6, tPlO3.zYD7SXW6) && this.xINpNt2d == tPlO3.xINpNt2d && Intrinsics.areEqual(this.fdmP9GD, tPlO3.fdmP9GD) && Intrinsics.areEqual(this.vskcqLTQ, tPlO3.vskcqLTQ) && Intrinsics.areEqual(this.pz7TsV, tPlO3.pz7TsV) && this.dNE3s == tPlO3.dNE3s && Intrinsics.areEqual(this.i2VlO, tPlO3.i2VlO) && this.zigsCJW == tPlO3.zigsCJW && this.ca3iT == tPlO3.ca3iT && this.bBHqyf == tPlO3.bBHqyf && Intrinsics.areEqual(this.xnFvJEz, tPlO3.xnFvJEz) && Intrinsics.areEqual(this.cOkM2, tPlO3.cOkM2) && Intrinsics.areEqual(this.sRtu3PUY, tPlO3.sRtu3PUY) && Intrinsics.areEqual(this.ytgMq, tPlO3.ytgMq) && Intrinsics.areEqual(this.lw3QOa, tPlO3.lw3QOa) && Intrinsics.areEqual(this.qLTwSRg, tPlO3.qLTwSRg) && this.kEFka3 == tPlO3.kEFka3 && this.nhkrxQ == tPlO3.nhkrxQ && this.gzG2nSGx == tPlO3.gzG2nSGx && this.aunfN == tPlO3.aunfN && Intrinsics.areEqual(this.lxTJQA, tPlO3.lxTJQA) && this.c7YX1WU9 == tPlO3.c7YX1WU9 && Intrinsics.areEqual(this.unpHX, tPlO3.unpHX) && Intrinsics.areEqual(this.jac3rpKK, tPlO3.jac3rpKK) && Intrinsics.areEqual(this.egwiL, tPlO3.egwiL) && Intrinsics.areEqual(this.hPPIn, tPlO3.hPPIn) && this.tEbMphw == tPlO3.tEbMphw && Intrinsics.areEqual(this.vzUOf, tPlO3.vzUOf);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x008a  */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compareTo(TPlO3 other) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(other, "other");
        RFQ3AA8 rfq3aa8 = other.tEbMphw;
        RFQ3AA8 rfq3aa9 = RFQ3AA8.SuperAdmin;
        boolean z10 = rfq3aa8 == rfq3aa9;
        RFQ3AA8 rfq3aa10 = this.tEbMphw;
        boolean z11 = rfq3aa10 == rfq3aa9;
        RFQ3AA8 rfq3aa11 = RFQ3AA8.Admin;
        boolean z12 = rfq3aa8 == rfq3aa11;
        boolean z13 = rfq3aa10 == rfq3aa11;
        boolean z14 = this.nhkrxQ;
        if (!z14 && other.nhkrxQ) {
            return 1;
        }
        if (z14 && !other.nhkrxQ) {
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
        String str = this.xnFvJEz;
        boolean z15 = str != null && Bv3FS.mTWLV(str);
        String str2 = other.xnFvJEz;
        boolean z16 = str2 != null && Bv3FS.mTWLV(str2);
        if (z15 && !z16) {
            return 1;
        }
        if (!z15 && z16) {
            return -1;
        }
        String str3 = this.xnFvJEz;
        if (str3 != null) {
            Locale locale = Locale.ROOT;
            String lowerCase2 = str3.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (lowerCase2 != null) {
                String str4 = other.xnFvJEz;
                if (str4 != null) {
                    lowerCase = str4.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase == null) {
                        lowerCase = "";
                    }
                } else {
                    lowerCase = "";
                }
                return lowerCase2.compareTo(lowerCase);
            }
        }
        return 0;
    }

    public final Boolean f4bPf() {
        return this.egwiL;
    }

    public final void fIz14cTt(String str) {
        this.xnFvJEz = str;
    }

    public final boolean fk0tr() {
        return this.gzG2nSGx;
    }

    public final boolean gA0EO() {
        return this.dNE3s;
    }

    public int hashCode() {
        String str = this.njNibPNp;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.vo5p9AUA)) * 31;
        RFQ3AA8 rfq3aa8 = this.gmzPK;
        int iHashCode2 = (iHashCode + (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 31;
        String str2 = this.zYD7SXW6;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.xINpNt2d.hashCode()) * 31;
        String str3 = this.fdmP9GD;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.vskcqLTQ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.pz7TsV;
        int iHashCode6 = (((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.dNE3s)) * 31;
        String str6 = this.i2VlO;
        int iHashCode7 = (((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.zigsCJW)) * 31) + Boolean.hashCode(this.ca3iT)) * 31;
        RegistrationStatus registrationStatus = this.bBHqyf;
        int iHashCode8 = (iHashCode7 + (registrationStatus == null ? 0 : registrationStatus.hashCode())) * 31;
        String str7 = this.xnFvJEz;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.cOkM2;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        VI3TfJlk vI3TfJlk = this.sRtu3PUY;
        int iHashCode11 = (iHashCode10 + (vI3TfJlk == null ? 0 : vI3TfJlk.hashCode())) * 31;
        String str9 = this.ytgMq;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.lw3QOa;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.qLTwSRg;
        int iHashCode14 = (((((((((iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31) + Boolean.hashCode(this.kEFka3)) * 31) + Boolean.hashCode(this.nhkrxQ)) * 31) + Boolean.hashCode(this.gzG2nSGx)) * 31) + Boolean.hashCode(this.aunfN)) * 31;
        String str12 = this.lxTJQA;
        int iHashCode15 = (((iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31) + Boolean.hashCode(this.c7YX1WU9)) * 31;
        String str13 = this.unpHX;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        ChatPayeeUser chatPayeeUser = this.jac3rpKK;
        int iHashCode17 = (iHashCode16 + (chatPayeeUser == null ? 0 : chatPayeeUser.hashCode())) * 31;
        Boolean bool = this.egwiL;
        int iHashCode18 = (iHashCode17 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str14 = this.hPPIn;
        int iHashCode19 = (((iHashCode18 + (str14 == null ? 0 : str14.hashCode())) * 31) + this.tEbMphw.hashCode()) * 31;
        String str15 = this.vzUOf;
        return iHashCode19 + (str15 != null ? str15.hashCode() : 0);
    }

    public final String jAM6dcNA() {
        return this.vzUOf;
    }

    public final String jdF33N() {
        return this.ytgMq;
    }

    public final void m7KrVcu(String str) {
        this.zYD7SXW6 = str;
    }

    public final RegistrationStatus mK94T() {
        return this.bBHqyf;
    }

    public final void myMyVU(boolean z10) {
        this.gzG2nSGx = z10;
    }

    public final String n84TFkA9() {
        return this.qLTwSRg;
    }

    public final boolean nyeBEo() {
        return this.zigsCJW;
    }

    public final String oZ7qYn() {
        return this.vskcqLTQ;
    }

    public final TPlO3 osx7Pl0E(String str, boolean z10, RFQ3AA8 rfq3aa8, String str2, UserType userType, String str3, String str4, String str5, boolean z11, String str6, boolean z12, boolean z13, RegistrationStatus registrationStatus, String str7, String str8, VI3TfJlk vI3TfJlk, String str9, String str10, String str11, boolean z14, boolean z15, boolean z16, boolean z17, String str12, boolean z18, String str13, ChatPayeeUser chatPayeeUser, Boolean bool, String str14, RFQ3AA8 groupUserType, String str15) {
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(groupUserType, "groupUserType");
        return new TPlO3(str, z10, rfq3aa8, str2, userType, str3, str4, str5, z11, str6, z12, z13, registrationStatus, str7, str8, vI3TfJlk, str9, str10, str11, z14, z15, z16, z17, str12, z18, str13, chatPayeeUser, bool, str14, groupUserType, str15);
    }

    public final String oyaOvpOs() {
        return this.xnFvJEz;
    }

    public final ChatPayeeUser q1ORKN() {
        return this.jac3rpKK;
    }

    public final String qLLw0g() {
        return this.i2VlO;
    }

    public final String rJCQt16() {
        return this.njNibPNp;
    }

    public final RFQ3AA8 rjljd6i() {
        return this.gmzPK;
    }

    public final void rrOpSI(boolean z10) {
        this.aunfN = z10;
    }

    public final VI3TfJlk rtsRj() {
        return this.sRtu3PUY;
    }

    public final void sgXstV(String str) {
        this.lxTJQA = str;
    }

    public String toString() {
        return "UserInfoMetaData(id=" + this.njNibPNp + ", isFromContact=" + this.vo5p9AUA + ", avatarColor=" + this.gmzPK + ", phoneNumber=" + this.zYD7SXW6 + ", userType=" + this.xINpNt2d + ", locationString=" + this.fdmP9GD + ", address=" + this.vskcqLTQ + ", paytmChannelId=" + this.pz7TsV + ", isBusinessNameAvailable=" + this.dNE3s + ", businessName=" + this.i2VlO + ", showMaskedPhoneNumber=" + this.zigsCJW + ", shouldPersistUnmaskedPhoneNo=" + this.ca3iT + ", registrationStatus=" + this.bBHqyf + ", name=" + this.xnFvJEz + ", profileImage=" + this.cOkM2 + ", member=" + this.sRtu3PUY + ", verifiedName=" + this.ytgMq + ", primaryBankName=" + this.lw3QOa + ", phoneName=" + this.qLTwSRg + ", isGroupAdmin=" + this.kEFka3 + ", isMe=" + this.nhkrxQ + ", isClickable=" + this.gzG2nSGx + ", isSelected=" + this.aunfN + ", displayPhoneNumber=" + this.lxTJQA + ", isDividerVisible=" + this.c7YX1WU9 + ", bankSubtitle=" + this.unpHX + ", chatPayeeUser=" + this.jac3rpKK + ", isUserDeactivated=" + this.egwiL + ", countryCode=" + this.hPPIn + ", groupUserType=" + this.tEbMphw + ", identifier=" + this.vzUOf + ")";
    }

    public final String uTIfLNK0() {
        return this.hPPIn;
    }

    public final String uYRSwDm() {
        return this.lxTJQA;
    }

    public final UserType wtGiK9b() {
        return this.xINpNt2d;
    }

    public final void ydGaB1bU(boolean z10) {
        this.kEFka3 = z10;
    }

    public final RFQ3AA8 yxejkub() {
        return this.tEbMphw;
    }

    public final boolean z3luKc() {
        return this.vo5p9AUA;
    }

    public final String zPJpxWz() {
        return this.unpHX;
    }

    public /* synthetic */ TPlO3(String str, boolean z10, RFQ3AA8 rfq3aa8, String str2, UserType userType, String str3, String str4, String str5, boolean z11, String str6, boolean z12, boolean z13, RegistrationStatus registrationStatus, String str7, String str8, VI3TfJlk vI3TfJlk, String str9, String str10, String str11, boolean z14, boolean z15, boolean z16, boolean z17, String str12, boolean z18, String str13, ChatPayeeUser chatPayeeUser, Boolean bool, String str14, RFQ3AA8 rfq3aa9, String str15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : rfq3aa8, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? UserType.CUSTOMER : userType, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? false : z11, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str6, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z12, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z13, (i10 & 4096) != 0 ? null : registrationStatus, (i10 & 8192) != 0 ? "" : str7, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) == 0 ? str8 : "", (32768 & i10) != 0 ? null : vI3TfJlk, (i10 & 65536) != 0 ? null : str9, (i10 & 131072) != 0 ? null : str10, (i10 & 262144) != 0 ? null : str11, (i10 & 524288) != 0 ? false : z14, (i10 & 1048576) != 0 ? false : z15, (i10 & 2097152) != 0 ? false : z16, (i10 & 4194304) != 0 ? false : z17, (i10 & 8388608) != 0 ? null : str12, (i10 & 16777216) != 0 ? true : z18, (i10 & 33554432) != 0 ? null : str13, (i10 & 67108864) != 0 ? null : chatPayeeUser, (i10 & 134217728) != 0 ? Boolean.FALSE : bool, (i10 & 268435456) != 0 ? null : str14, (i10 & 536870912) != 0 ? RFQ3AA8.Member : rfq3aa9, (i10 & 1073741824) != 0 ? null : str15);
    }
}
