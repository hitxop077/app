package com.paytmbank.bankmt;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class a0 implements Parcelable {
    public String aunfN;
    public String bBHqyf;
    public Boolean c7YX1WU9;
    public String cOkM2;
    public String ca3iT;
    public String dNE3s;
    public String fdmP9GD;
    public String gmzPK;
    public String gzG2nSGx;
    public String i2VlO;
    public Boolean jac3rpKK;
    public Double kEFka3;
    public String lw3QOa;
    public String lxTJQA;
    public String nhkrxQ;
    public String njNibPNp;
    public String pz7TsV;
    public String qLTwSRg;
    public String sRtu3PUY;
    public String unpHX;
    public String vo5p9AUA;
    public String vskcqLTQ;
    public String xINpNt2d;
    public String xnFvJEz;
    public String ytgMq;
    public String zYD7SXW6;
    public String zigsCJW;
    public static final MY3jR egwiL = new MY3jR(null);
    public static final Parcelable.Creator<a0> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final a0[] newArray(int i10) {
            return new a0[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final a0 createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return a0.egwiL.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(a0 a0Var, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(a0Var, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            a0Var.aXYSYCVY(parcel, i10);
        }

        public a0 eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new a0(parcel);
        }

        public MY3jR() {
        }
    }

    public a0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, Double d10, String str20, String str21, String str22, String str23, Boolean bool, String str24, Boolean bool2) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
        this.zYD7SXW6 = str4;
        this.xINpNt2d = str5;
        this.fdmP9GD = str6;
        this.vskcqLTQ = str7;
        this.pz7TsV = str8;
        this.dNE3s = str9;
        this.i2VlO = str10;
        this.zigsCJW = str11;
        this.ca3iT = str12;
        this.bBHqyf = str13;
        this.xnFvJEz = str14;
        this.cOkM2 = str15;
        this.sRtu3PUY = str16;
        this.ytgMq = str17;
        this.lw3QOa = str18;
        this.qLTwSRg = str19;
        this.kEFka3 = d10;
        this.nhkrxQ = str20;
        this.gzG2nSGx = str21;
        this.aunfN = str22;
        this.lxTJQA = str23;
        this.c7YX1WU9 = bool;
        this.unpHX = str24;
        this.jac3rpKK = bool2;
    }

    public final void aXYSYCVY(Parcel parcel, int i10) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.njNibPNp);
        parcel.writeString(this.vo5p9AUA);
        parcel.writeString(this.gmzPK);
        parcel.writeString(this.zYD7SXW6);
        parcel.writeString(this.xINpNt2d);
        parcel.writeString(this.fdmP9GD);
        parcel.writeString(this.vskcqLTQ);
        parcel.writeString(this.pz7TsV);
        parcel.writeString(this.dNE3s);
        parcel.writeString(this.i2VlO);
        parcel.writeString(this.zigsCJW);
        parcel.writeString(this.ca3iT);
        parcel.writeString(this.bBHqyf);
        parcel.writeString(this.xnFvJEz);
        parcel.writeString(this.cOkM2);
        parcel.writeString(this.sRtu3PUY);
        parcel.writeString(this.ytgMq);
        parcel.writeString(this.lw3QOa);
        parcel.writeString(this.qLTwSRg);
        parcel.writeString(String.valueOf(this.kEFka3));
        parcel.writeString(this.nhkrxQ);
        parcel.writeString(this.gzG2nSGx);
        parcel.writeString(this.aunfN);
        parcel.writeString(this.lxTJQA);
        Boolean bool = this.c7YX1WU9;
        Boolean bool2 = Boolean.TRUE;
        parcel.writeByte(Intrinsics.areEqual(bool, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeString(this.unpHX);
        parcel.writeByte(Intrinsics.areEqual(this.jac3rpKK, bool2) ? (byte) 1 : (byte) 0);
    }

    public final void dUI84(Boolean bool) {
        this.c7YX1WU9 = bool;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void eLbhX59K(Boolean bool) {
        this.jac3rpKK = bool;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.areEqual(this.njNibPNp, a0Var.njNibPNp) && Intrinsics.areEqual(this.vo5p9AUA, a0Var.vo5p9AUA) && Intrinsics.areEqual(this.gmzPK, a0Var.gmzPK) && Intrinsics.areEqual(this.zYD7SXW6, a0Var.zYD7SXW6) && Intrinsics.areEqual(this.xINpNt2d, a0Var.xINpNt2d) && Intrinsics.areEqual(this.fdmP9GD, a0Var.fdmP9GD) && Intrinsics.areEqual(this.vskcqLTQ, a0Var.vskcqLTQ) && Intrinsics.areEqual(this.pz7TsV, a0Var.pz7TsV) && Intrinsics.areEqual(this.dNE3s, a0Var.dNE3s) && Intrinsics.areEqual(this.i2VlO, a0Var.i2VlO) && Intrinsics.areEqual(this.zigsCJW, a0Var.zigsCJW) && Intrinsics.areEqual(this.ca3iT, a0Var.ca3iT) && Intrinsics.areEqual(this.bBHqyf, a0Var.bBHqyf) && Intrinsics.areEqual(this.xnFvJEz, a0Var.xnFvJEz) && Intrinsics.areEqual(this.cOkM2, a0Var.cOkM2) && Intrinsics.areEqual(this.sRtu3PUY, a0Var.sRtu3PUY) && Intrinsics.areEqual(this.ytgMq, a0Var.ytgMq) && Intrinsics.areEqual(this.lw3QOa, a0Var.lw3QOa) && Intrinsics.areEqual(this.qLTwSRg, a0Var.qLTwSRg) && Intrinsics.areEqual((Object) this.kEFka3, (Object) a0Var.kEFka3) && Intrinsics.areEqual(this.nhkrxQ, a0Var.nhkrxQ) && Intrinsics.areEqual(this.gzG2nSGx, a0Var.gzG2nSGx) && Intrinsics.areEqual(this.aunfN, a0Var.aunfN) && Intrinsics.areEqual(this.lxTJQA, a0Var.lxTJQA) && Intrinsics.areEqual(this.c7YX1WU9, a0Var.c7YX1WU9) && Intrinsics.areEqual(this.unpHX, a0Var.unpHX) && Intrinsics.areEqual(this.jac3rpKK, a0Var.jac3rpKK);
    }

    public int hashCode() {
        String str = this.njNibPNp;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.vo5p9AUA;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gmzPK;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zYD7SXW6;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.xINpNt2d;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.fdmP9GD;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.vskcqLTQ;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.pz7TsV;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.dNE3s;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.i2VlO;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.zigsCJW;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.ca3iT;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.bBHqyf;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.xnFvJEz;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.cOkM2;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.sRtu3PUY;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.ytgMq;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.lw3QOa;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.qLTwSRg;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Double d10 = this.kEFka3;
        int iHashCode20 = (iHashCode19 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str20 = this.nhkrxQ;
        int iHashCode21 = (iHashCode20 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.gzG2nSGx;
        int iHashCode22 = (iHashCode21 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.aunfN;
        int iHashCode23 = (iHashCode22 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.lxTJQA;
        int iHashCode24 = (iHashCode23 + (str23 == null ? 0 : str23.hashCode())) * 31;
        Boolean bool = this.c7YX1WU9;
        int iHashCode25 = (iHashCode24 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str24 = this.unpHX;
        int iHashCode26 = (iHashCode25 + (str24 == null ? 0 : str24.hashCode())) * 31;
        Boolean bool2 = this.jac3rpKK;
        return iHashCode26 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final void ivfTYNl(String str) {
        this.lxTJQA = str;
    }

    public final String mTWLV() {
        return this.gzG2nSGx;
    }

    public final void oZ7qYn(String str) {
        this.gzG2nSGx = str;
    }

    public final String osx7Pl0E() {
        return this.njNibPNp;
    }

    public final void q1ORKN(String str) {
        this.aunfN = str;
    }

    public final String qLLw0g() {
        return this.aunfN;
    }

    public final Boolean rJCQt16() {
        return this.jac3rpKK;
    }

    public final Double rjljd6i() {
        return this.kEFka3;
    }

    public String toString() {
        return "BankMtSenderData(name=" + this.njNibPNp + ", imageURL=" + this.vo5p9AUA + ", phoneNumber=" + this.gmzPK + ", mpin=" + this.zYD7SXW6 + ", payeePhoneNo=" + this.xINpNt2d + ", selectedPaymentModeIdentifier=" + this.fdmP9GD + ", accRefId=" + this.vskcqLTQ + ", receiverBankingName=" + this.pz7TsV + ", accountNumber=" + this.dNE3s + ", maskedAccountNumber=" + this.i2VlO + ", bankName=" + this.zigsCJW + ", mIfscCode=" + this.ca3iT + ", mRefId=" + this.bBHqyf + ", mPpbAccountNumber=" + this.xnFvJEz + ", mPayeeAddress=" + this.cOkM2 + ", mMcc=" + this.sRtu3PUY + ", mRefUrl=" + this.ytgMq + ", mUpiTranLogId=" + this.lw3QOa + ", minAmountDeeplink=" + this.qLTwSRg + ", paytmWalletBalance=" + this.kEFka3 + ", walletGrade=" + this.nhkrxQ + ", isLimitAllowed=" + this.gzG2nSGx + ", walletRBIType=" + this.aunfN + ", freezeCode=" + this.lxTJQA + ", walletTwoFAEnabled=" + this.c7YX1WU9 + ", walletTwoFAMinAmount=" + this.unpHX + ", isPasscodeExist=" + this.jac3rpKK + ")";
    }

    public final Boolean uTIfLNK0() {
        return this.c7YX1WU9;
    }

    public final void uYRSwDm(String str) {
        this.unpHX = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        egwiL.aXYSYCVY(this, dest, i10);
    }

    public final String yxejkub() {
        return this.unpHX;
    }

    public final void zDWsfFRp(Double d10) {
        this.kEFka3 = d10;
    }

    public final void zPJpxWz(String str) {
        this.nhkrxQ = str;
    }

    public /* synthetic */ a0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, Double d10, String str20, String str21, String str22, String str23, Boolean bool, String str24, Boolean bool2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12, (i10 & 4096) != 0 ? null : str13, (i10 & 8192) != 0 ? null : str14, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str15, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str16, (i10 & 65536) != 0 ? null : str17, (i10 & 131072) != 0 ? null : str18, (i10 & 262144) != 0 ? null : str19, (i10 & 524288) != 0 ? null : d10, (i10 & 1048576) != 0 ? null : str20, (i10 & 2097152) != 0 ? null : str21, (i10 & 4194304) != 0 ? null : str22, (i10 & 8388608) != 0 ? null : str23, (i10 & 16777216) != 0 ? null : bool, (i10 & 33554432) != 0 ? null : str24, (i10 & 67108864) != 0 ? null : bool2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a0(Parcel parcel) {
        Boolean boolValueOf;
        this(0 == true ? 1 : 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217727, null);
        Boolean boolValueOf2 = null;
        this.njNibPNp = parcel != null ? parcel.readString() : null;
        this.vo5p9AUA = parcel != null ? parcel.readString() : null;
        this.gmzPK = parcel != null ? parcel.readString() : null;
        this.zYD7SXW6 = parcel != null ? parcel.readString() : null;
        this.xINpNt2d = parcel != null ? parcel.readString() : null;
        this.fdmP9GD = parcel != null ? parcel.readString() : null;
        this.vskcqLTQ = parcel != null ? parcel.readString() : null;
        this.pz7TsV = parcel != null ? parcel.readString() : null;
        this.dNE3s = parcel != null ? parcel.readString() : null;
        this.i2VlO = parcel != null ? parcel.readString() : null;
        this.zigsCJW = parcel != null ? parcel.readString() : null;
        this.ca3iT = parcel != null ? parcel.readString() : null;
        this.bBHqyf = parcel != null ? parcel.readString() : null;
        this.xnFvJEz = parcel != null ? parcel.readString() : null;
        this.cOkM2 = parcel != null ? parcel.readString() : null;
        this.sRtu3PUY = parcel != null ? parcel.readString() : null;
        this.ytgMq = parcel != null ? parcel.readString() : null;
        this.lw3QOa = parcel != null ? parcel.readString() : null;
        this.kEFka3 = parcel != null ? Double.valueOf(parcel.readDouble()) : null;
        this.nhkrxQ = parcel != null ? parcel.readString() : null;
        this.gzG2nSGx = parcel != null ? parcel.readString() : null;
        this.aunfN = parcel != null ? parcel.readString() : null;
        this.lxTJQA = parcel != null ? parcel.readString() : null;
        if (parcel != null) {
            boolValueOf = Boolean.valueOf(parcel.readByte() > 0);
        } else {
            boolValueOf = null;
        }
        this.c7YX1WU9 = boolValueOf;
        this.unpHX = parcel != null ? parcel.readString() : null;
        if (parcel != null) {
            boolValueOf2 = Boolean.valueOf(parcel.readByte() > 0);
        }
        this.jac3rpKK = boolValueOf2;
    }
}
