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
public final class X implements Parcelable {
    public String bBHqyf;
    public String cOkM2;
    public String ca3iT;
    public String dNE3s;
    public String fdmP9GD;
    public String gmzPK;
    public String i2VlO;
    public String lw3QOa;
    public String njNibPNp;
    public String pz7TsV;
    public Object qLTwSRg;
    public String sRtu3PUY;
    public String vo5p9AUA;
    public String vskcqLTQ;
    public String xINpNt2d;
    public Boolean xnFvJEz;
    public String ytgMq;
    public String zYD7SXW6;
    public Boolean zigsCJW;
    public static final MY3jR kEFka3 = new MY3jR(null);
    public static final Parcelable.Creator<X> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final X[] newArray(int i10) {
            return new X[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final X createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return X.kEFka3.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(X x10, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(x10, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            x10.aXYSYCVY(parcel, i10);
        }

        public X eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new X(parcel);
        }

        public MY3jR() {
        }
    }

    public X(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Boolean bool, String str11, String str12, Boolean bool2, String str13, String str14, String str15, String str16, Object obj) {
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
        this.ca3iT = str11;
        this.bBHqyf = str12;
        this.xnFvJEz = bool2;
        this.cOkM2 = str13;
        this.sRtu3PUY = str14;
        this.ytgMq = str15;
        this.lw3QOa = str16;
        this.qLTwSRg = obj;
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
        Boolean bool = this.zigsCJW;
        Boolean bool2 = Boolean.TRUE;
        parcel.writeByte(Intrinsics.areEqual(bool, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeString(this.ca3iT);
        parcel.writeString(this.bBHqyf);
        parcel.writeByte(Intrinsics.areEqual(this.xnFvJEz, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeString(this.cOkM2);
        parcel.writeString(this.sRtu3PUY);
        parcel.writeString(this.ytgMq);
        parcel.writeString(this.lw3QOa);
        parcel.writeString(String.valueOf(this.qLTwSRg));
    }

    public final String dUI84() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void eLbhX59K(Object obj) {
        this.qLTwSRg = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x10 = (X) obj;
        return Intrinsics.areEqual(this.njNibPNp, x10.njNibPNp) && Intrinsics.areEqual(this.vo5p9AUA, x10.vo5p9AUA) && Intrinsics.areEqual(this.gmzPK, x10.gmzPK) && Intrinsics.areEqual(this.zYD7SXW6, x10.zYD7SXW6) && Intrinsics.areEqual(this.xINpNt2d, x10.xINpNt2d) && Intrinsics.areEqual(this.fdmP9GD, x10.fdmP9GD) && Intrinsics.areEqual(this.vskcqLTQ, x10.vskcqLTQ) && Intrinsics.areEqual(this.pz7TsV, x10.pz7TsV) && Intrinsics.areEqual(this.dNE3s, x10.dNE3s) && Intrinsics.areEqual(this.i2VlO, x10.i2VlO) && Intrinsics.areEqual(this.zigsCJW, x10.zigsCJW) && Intrinsics.areEqual(this.ca3iT, x10.ca3iT) && Intrinsics.areEqual(this.bBHqyf, x10.bBHqyf) && Intrinsics.areEqual(this.xnFvJEz, x10.xnFvJEz) && Intrinsics.areEqual(this.cOkM2, x10.cOkM2) && Intrinsics.areEqual(this.sRtu3PUY, x10.sRtu3PUY) && Intrinsics.areEqual(this.ytgMq, x10.ytgMq) && Intrinsics.areEqual(this.lw3QOa, x10.lw3QOa) && Intrinsics.areEqual(this.qLTwSRg, x10.qLTwSRg);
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
        String str11 = this.ca3iT;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.bBHqyf;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Boolean bool2 = this.xnFvJEz;
        int iHashCode14 = (iHashCode13 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str13 = this.cOkM2;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.sRtu3PUY;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.ytgMq;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.lw3QOa;
        int iHashCode18 = (iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Object obj = this.qLTwSRg;
        return iHashCode18 + (obj != null ? obj.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.zYD7SXW6;
    }

    public final void jAM6dcNA(String str) {
        this.vskcqLTQ = str;
    }

    public final void mTWLV(String str) {
        this.pz7TsV = str;
    }

    public final void oZ7qYn(String str) {
        this.ytgMq = str;
    }

    public final void osx7Pl0E(String str) {
        this.vo5p9AUA = str;
    }

    public final String oyaOvpOs() {
        return this.fdmP9GD;
    }

    public final void q1ORKN(String str) {
        this.lw3QOa = str;
    }

    public final String qLLw0g() {
        return this.dNE3s;
    }

    public final String rJCQt16() {
        return this.vskcqLTQ;
    }

    public final String rjljd6i() {
        return this.njNibPNp;
    }

    public final String rtsRj() {
        return this.xINpNt2d;
    }

    public String toString() {
        return "BankMtReceiverData(name=" + this.njNibPNp + ", bankName=" + this.vo5p9AUA + ", imageURL=" + this.gmzPK + ", hexColorString=" + this.zYD7SXW6 + ", userVerifiedName=" + this.xINpNt2d + ", userVerifiedNameInfo=" + this.fdmP9GD + ", userInitials=" + this.vskcqLTQ + ", phoneNumber=" + this.pz7TsV + ", nameSubHeader=" + this.dNE3s + ", contactBookName=" + this.i2VlO + ", isMobileNumberMasked=" + this.zigsCJW + ", type=" + this.ca3iT + ", nickName=" + this.bBHqyf + ", isSelfTransfer=" + this.xnFvJEz + ", userType=" + this.cOkM2 + ", accountType=" + this.sRtu3PUY + ", custId=" + this.ytgMq + ", limitFreeze=" + this.lw3QOa + ", requestGuid=" + this.qLTwSRg + ")";
    }

    public final String uTIfLNK0() {
        return this.bBHqyf;
    }

    public final void uYRSwDm(String str) {
        this.njNibPNp = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        kEFka3.aXYSYCVY(this, dest, i10);
    }

    public final String yxejkub() {
        return this.pz7TsV;
    }

    public final void zDWsfFRp(String str) {
        this.sRtu3PUY = str;
    }

    public final void zPJpxWz(String str) {
        this.gmzPK = str;
    }

    public /* synthetic */ X(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Boolean bool, String str11, String str12, Boolean bool2, String str13, String str14, String str15, String str16, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : bool, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str11, (i10 & 4096) != 0 ? null : str12, (i10 & 8192) != 0 ? Boolean.FALSE : bool2, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str13, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str14, (i10 & 65536) != 0 ? null : str15, (i10 & 131072) != 0 ? null : str16, (i10 & 262144) != 0 ? null : obj);
    }

    public X(Parcel parcel) {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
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
        this.zigsCJW = Boolean.valueOf((parcel != null ? parcel.readByte() : (byte) 0) > 0);
        this.ca3iT = parcel != null ? parcel.readString() : null;
        this.bBHqyf = parcel != null ? parcel.readString() : null;
        this.xnFvJEz = Boolean.valueOf((parcel != null ? parcel.readByte() : (byte) 0) > 0);
        this.cOkM2 = parcel != null ? parcel.readString() : null;
        this.sRtu3PUY = parcel != null ? parcel.readString() : null;
        this.ytgMq = parcel != null ? parcel.readString() : null;
        this.lw3QOa = parcel != null ? parcel.readString() : null;
        this.qLTwSRg = parcel != null ? parcel.readString() : null;
    }
}
