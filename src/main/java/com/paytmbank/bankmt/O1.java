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
public final class O1 implements Parcelable {
    public static final Parcelable.Creator<O1> CREATOR = new MY3jR();
    public Boolean bBHqyf;
    public String cOkM2;
    public Boolean ca3iT;
    public String dNE3s;
    public String fdmP9GD;
    public String gmzPK;
    public String i2VlO;
    public boolean lw3QOa;
    public String njNibPNp;
    public String pz7TsV;
    public Integer sRtu3PUY;
    public String vo5p9AUA;
    public String vskcqLTQ;
    public String xINpNt2d;
    public String xnFvJEz;
    public F1 ytgMq;
    public String zYD7SXW6;
    public Boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final O1[] newArray(int i10) {
            return new O1[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final O1 createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            Boolean bool = boolValueOf2;
            String string11 = parcel.readString();
            Integer numValueOf = null;
            Boolean bool2 = boolValueOf3;
            String string12 = parcel.readString();
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new O1(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, boolValueOf, bool, bool2, string11, string12, numValueOf, F1.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
        }
    }

    public O1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Boolean bool, Boolean bool2, Boolean bool3, String str11, String str12, Integer num, F1 twoFaWalletDetails, boolean z10) {
        Intrinsics.checkNotNullParameter(twoFaWalletDetails, "twoFaWalletDetails");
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
        this.zigsCJW = bool;
        this.ca3iT = bool2;
        this.bBHqyf = bool3;
        this.xnFvJEz = str11;
        this.cOkM2 = str12;
        this.sRtu3PUY = num;
        this.ytgMq = twoFaWalletDetails;
        this.lw3QOa = z10;
    }

    public final void aXYSYCVY(Boolean bool) {
        this.ca3iT = bool;
    }

    public final String bsO5Vo() {
        return this.vskcqLTQ;
    }

    public final F1 c1pvtY() {
        return this.ytgMq;
    }

    public final String dUI84() {
        return this.cOkM2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void eImdmIyv(String str) {
        this.zYD7SXW6 = str;
    }

    public final void eLbhX59K(String str) {
        this.gmzPK = str;
    }

    public final boolean eTQUrp() {
        return this.lw3QOa;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O1)) {
            return false;
        }
        O1 o10 = (O1) obj;
        return Intrinsics.areEqual(this.njNibPNp, o10.njNibPNp) && Intrinsics.areEqual(this.vo5p9AUA, o10.vo5p9AUA) && Intrinsics.areEqual(this.gmzPK, o10.gmzPK) && Intrinsics.areEqual(this.zYD7SXW6, o10.zYD7SXW6) && Intrinsics.areEqual(this.xINpNt2d, o10.xINpNt2d) && Intrinsics.areEqual(this.fdmP9GD, o10.fdmP9GD) && Intrinsics.areEqual(this.vskcqLTQ, o10.vskcqLTQ) && Intrinsics.areEqual(this.pz7TsV, o10.pz7TsV) && Intrinsics.areEqual(this.dNE3s, o10.dNE3s) && Intrinsics.areEqual(this.i2VlO, o10.i2VlO) && Intrinsics.areEqual(this.zigsCJW, o10.zigsCJW) && Intrinsics.areEqual(this.ca3iT, o10.ca3iT) && Intrinsics.areEqual(this.bBHqyf, o10.bBHqyf) && Intrinsics.areEqual(this.xnFvJEz, o10.xnFvJEz) && Intrinsics.areEqual(this.cOkM2, o10.cOkM2) && Intrinsics.areEqual(this.sRtu3PUY, o10.sRtu3PUY) && Intrinsics.areEqual(this.ytgMq, o10.ytgMq) && this.lw3QOa == o10.lw3QOa;
    }

    public final String eszJ2B0a() {
        return this.gmzPK;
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
        Boolean bool = this.zigsCJW;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.ca3iT;
        int iHashCode12 = (iHashCode11 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.bBHqyf;
        int iHashCode13 = (iHashCode12 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str11 = this.xnFvJEz;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.cOkM2;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num = this.sRtu3PUY;
        return ((((iHashCode15 + (num != null ? num.hashCode() : 0)) * 31) + this.ytgMq.hashCode()) * 31) + Boolean.hashCode(this.lw3QOa);
    }

    public final void ivfTYNl(Boolean bool) {
        this.bBHqyf = bool;
    }

    public final String jAM6dcNA() {
        return this.pz7TsV;
    }

    public final String mK94T() {
        return this.zYD7SXW6;
    }

    public final String mTWLV() {
        return this.dNE3s;
    }

    public final void n84TFkA9(String str) {
        this.vskcqLTQ = str;
    }

    public final void oZ7qYn(Boolean bool) {
        this.zigsCJW = bool;
    }

    public final void osx7Pl0E(String str) {
        this.cOkM2 = str;
    }

    public final String oyaOvpOs() {
        return this.njNibPNp;
    }

    public final Boolean q1ORKN() {
        return this.zigsCJW;
    }

    public final void qLLw0g(String str) {
        this.xINpNt2d = str;
    }

    public final void rJCQt16(String str) {
        this.vo5p9AUA = str;
    }

    public final void rjljd6i(String str) {
        this.fdmP9GD = str;
    }

    public final void rtsRj(String str) {
        this.pz7TsV = str;
    }

    public final void sMxPLer(String str) {
        this.xnFvJEz = str;
    }

    public String toString() {
        return "WalletPaymentModelForMT(receiverName=" + this.njNibPNp + ", receiverDisplayName=" + this.vo5p9AUA + ", amount=" + this.gmzPK + ", walletBalance=" + this.zYD7SXW6 + ", message=" + this.xINpNt2d + ", email=" + this.fdmP9GD + ", receiverProfileURL=" + this.vskcqLTQ + ", receiverMobileNumber=" + this.pz7TsV + ", receiverCustId=" + this.dNE3s + ", primaryVPA=" + this.i2VlO + ", invokeAddMoney=" + this.zigsCJW + ", appEvoke=" + this.ca3iT + ", isFromChat=" + this.bBHqyf + ", senderName=" + this.xnFvJEz + ", displayColorHex=" + this.cOkM2 + ", source=" + this.sRtu3PUY + ", twoFaWalletDetails=" + this.ytgMq + ", isPCFailed=" + this.lw3QOa + ")";
    }

    public final void uTIfLNK0(String str) {
        this.i2VlO = str;
    }

    public final String uYRSwDm() {
        return this.xINpNt2d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.njNibPNp);
        dest.writeString(this.vo5p9AUA);
        dest.writeString(this.gmzPK);
        dest.writeString(this.zYD7SXW6);
        dest.writeString(this.xINpNt2d);
        dest.writeString(this.fdmP9GD);
        dest.writeString(this.vskcqLTQ);
        dest.writeString(this.pz7TsV);
        dest.writeString(this.dNE3s);
        dest.writeString(this.i2VlO);
        Boolean bool = this.zigsCJW;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.ca3iT;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.bBHqyf;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.xnFvJEz);
        dest.writeString(this.cOkM2);
        Integer num = this.sRtu3PUY;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        this.ytgMq.writeToParcel(dest, i10);
        dest.writeInt(this.lw3QOa ? 1 : 0);
    }

    public final void yxejkub(String str) {
        this.dNE3s = str;
    }

    public final Boolean zDWsfFRp() {
        return this.ca3iT;
    }

    public final String zPJpxWz() {
        return this.fdmP9GD;
    }

    public /* synthetic */ O1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Boolean bool, Boolean bool2, Boolean bool3, String str11, String str12, Integer num, F1 f10, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : bool, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : bool2, (i10 & 4096) != 0 ? null : bool3, (i10 & 8192) != 0 ? null : str11, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str12, (32768 & i10) != 0 ? null : num, f10, (i10 & 131072) != 0 ? false : z10);
    }
}
