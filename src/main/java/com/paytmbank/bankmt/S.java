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
public final class S implements Parcelable {
    public String bBHqyf;
    public long cOkM2;
    public String ca3iT;
    public String dNE3s;
    public String fdmP9GD;
    public String gmzPK;
    public String i2VlO;
    public String kEFka3;
    public String lw3QOa;
    public String nhkrxQ;
    public String njNibPNp;
    public Integer pz7TsV;
    public String qLTwSRg;
    public long sRtu3PUY;
    public Double vo5p9AUA;
    public String vskcqLTQ;
    public String xINpNt2d;
    public long xnFvJEz;
    public String ytgMq;
    public String zYD7SXW6;
    public String zigsCJW;
    public static final MY3jR gzG2nSGx = new MY3jR(null);
    public static final Parcelable.Creator<S> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final S[] newArray(int i10) {
            return new S[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final S createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return S.gzG2nSGx.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(S s10, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(s10, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            s10.aXYSYCVY(parcel, i10);
        }

        public S eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new S(parcel);
        }

        public MY3jR() {
        }
    }

    public S(String str, Double d10, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, String str10, String str11, long j10, long j11, long j12, String str12, String str13, String str14, String str15, String str16) {
        this.njNibPNp = str;
        this.vo5p9AUA = d10;
        this.gmzPK = str2;
        this.zYD7SXW6 = str3;
        this.xINpNt2d = str4;
        this.fdmP9GD = str5;
        this.vskcqLTQ = str6;
        this.pz7TsV = num;
        this.dNE3s = str7;
        this.i2VlO = str8;
        this.zigsCJW = str9;
        this.ca3iT = str10;
        this.bBHqyf = str11;
        this.xnFvJEz = j10;
        this.cOkM2 = j11;
        this.sRtu3PUY = j12;
        this.ytgMq = str12;
        this.lw3QOa = str13;
        this.qLTwSRg = str14;
        this.kEFka3 = str15;
        this.nhkrxQ = str16;
    }

    public final void aXYSYCVY(Parcel parcel, int i10) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.njNibPNp);
        Double d10 = this.vo5p9AUA;
        parcel.writeDouble(d10 != null ? d10.doubleValue() : 0.0d);
        parcel.writeString(this.gmzPK);
        parcel.writeString(this.zYD7SXW6);
        parcel.writeString(this.xINpNt2d);
        parcel.writeString(this.fdmP9GD);
        parcel.writeString(this.vskcqLTQ);
        parcel.writeValue(this.pz7TsV);
        parcel.writeString(this.dNE3s);
        parcel.writeString(this.i2VlO);
        parcel.writeString(this.zigsCJW);
        parcel.writeString(this.ca3iT);
        parcel.writeString(this.bBHqyf);
        parcel.writeLong(this.xnFvJEz);
        parcel.writeLong(this.cOkM2);
        parcel.writeLong(this.sRtu3PUY);
        parcel.writeString(this.ytgMq);
        parcel.writeString(this.lw3QOa);
        parcel.writeString(this.qLTwSRg);
        parcel.writeString(this.kEFka3);
        parcel.writeString(this.nhkrxQ);
    }

    public final String dUI84() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void eLbhX59K(Double d10) {
        this.vo5p9AUA = d10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s10 = (S) obj;
        return Intrinsics.areEqual(this.njNibPNp, s10.njNibPNp) && Intrinsics.areEqual((Object) this.vo5p9AUA, (Object) s10.vo5p9AUA) && Intrinsics.areEqual(this.gmzPK, s10.gmzPK) && Intrinsics.areEqual(this.zYD7SXW6, s10.zYD7SXW6) && Intrinsics.areEqual(this.xINpNt2d, s10.xINpNt2d) && Intrinsics.areEqual(this.fdmP9GD, s10.fdmP9GD) && Intrinsics.areEqual(this.vskcqLTQ, s10.vskcqLTQ) && Intrinsics.areEqual(this.pz7TsV, s10.pz7TsV) && Intrinsics.areEqual(this.dNE3s, s10.dNE3s) && Intrinsics.areEqual(this.i2VlO, s10.i2VlO) && Intrinsics.areEqual(this.zigsCJW, s10.zigsCJW) && Intrinsics.areEqual(this.ca3iT, s10.ca3iT) && Intrinsics.areEqual(this.bBHqyf, s10.bBHqyf) && this.xnFvJEz == s10.xnFvJEz && this.cOkM2 == s10.cOkM2 && this.sRtu3PUY == s10.sRtu3PUY && Intrinsics.areEqual(this.ytgMq, s10.ytgMq) && Intrinsics.areEqual(this.lw3QOa, s10.lw3QOa) && Intrinsics.areEqual(this.qLTwSRg, s10.qLTwSRg) && Intrinsics.areEqual(this.kEFka3, s10.kEFka3) && Intrinsics.areEqual(this.nhkrxQ, s10.nhkrxQ);
    }

    public int hashCode() {
        String str = this.njNibPNp;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d10 = this.vo5p9AUA;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str2 = this.gmzPK;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zYD7SXW6;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.xINpNt2d;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.fdmP9GD;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.vskcqLTQ;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.pz7TsV;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.dNE3s;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.i2VlO;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.zigsCJW;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.ca3iT;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.bBHqyf;
        int iHashCode13 = (((((((iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31) + Long.hashCode(this.xnFvJEz)) * 31) + Long.hashCode(this.cOkM2)) * 31) + Long.hashCode(this.sRtu3PUY)) * 31;
        String str12 = this.ytgMq;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.lw3QOa;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.qLTwSRg;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.kEFka3;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.nhkrxQ;
        return iHashCode17 + (str16 != null ? str16.hashCode() : 0);
    }

    public final Double ivfTYNl() {
        return this.vo5p9AUA;
    }

    public final String oZ7qYn() {
        return this.zYD7SXW6;
    }

    public final void osx7Pl0E(String str) {
        this.zYD7SXW6 = str;
    }

    public String toString() {
        return "BankMtPaymentData(txnId=" + this.njNibPNp + ", amount=" + this.vo5p9AUA + ", amountInString=" + this.gmzPK + ", notes=" + this.zYD7SXW6 + ", mcc=" + this.xINpNt2d + ", currency=" + this.fdmP9GD + ", purpose=" + this.vskcqLTQ + ", bgColor=" + this.pz7TsV + ", mNpciTrust=" + this.dNE3s + ", npciSalt=" + this.i2VlO + ", bankFlowType=" + this.zigsCJW + ", txnNote=" + this.ca3iT + ", destinationMessage=" + this.bBHqyf + ", paymentScanTime=" + this.xnFvJEz + ", paymentStartTime=" + this.cOkM2 + ", processStartTime=" + this.sRtu3PUY + ", globalAddressType=" + this.ytgMq + ", payerPPBAccountNumber=" + this.lw3QOa + ", fdRedemptionFlowType=" + this.qLTwSRg + ", txnCategory=" + this.kEFka3 + ", foreignAmount=" + this.nhkrxQ + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        gzG2nSGx.aXYSYCVY(this, dest, i10);
    }

    public final void zDWsfFRp(String str) {
        this.gmzPK = str;
    }

    public /* synthetic */ S(String str, Double d10, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, String str10, String str11, long j10, long j11, long j12, String str12, String str13, String str14, String str15, String str16, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : d10, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : num, (i10 & 256) != 0 ? null : str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str9, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str10, (i10 & 4096) != 0 ? null : str11, (i10 & 8192) != 0 ? -1L : j10, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? -1L : j11, (32768 & i10) == 0 ? j12 : -1L, (65536 & i10) != 0 ? null : str12, (i10 & 131072) != 0 ? null : str13, (i10 & 262144) != 0 ? null : str14, (i10 & 524288) != 0 ? null : str15, (i10 & 1048576) != 0 ? null : str16);
    }

    public S(Parcel parcel) {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, 2097151, null);
        this.njNibPNp = parcel != null ? parcel.readString() : null;
        this.vo5p9AUA = parcel != null ? Double.valueOf(parcel.readDouble()) : null;
        this.gmzPK = parcel != null ? parcel.readString() : null;
        this.zYD7SXW6 = parcel != null ? parcel.readString() : null;
        this.xINpNt2d = parcel != null ? parcel.readString() : null;
        this.fdmP9GD = parcel != null ? parcel.readString() : null;
        this.vskcqLTQ = parcel != null ? parcel.readString() : null;
        this.pz7TsV = (Integer) (parcel != null ? parcel.readValue(Integer.TYPE.getClassLoader()) : null);
        this.dNE3s = parcel != null ? parcel.readString() : null;
        this.i2VlO = parcel != null ? parcel.readString() : null;
        this.zigsCJW = parcel != null ? parcel.readString() : null;
        this.ca3iT = parcel != null ? parcel.readString() : null;
        this.bBHqyf = parcel != null ? parcel.readString() : null;
        if (parcel != null) {
            this.xnFvJEz = parcel.readLong();
            this.cOkM2 = parcel.readLong();
            this.sRtu3PUY = parcel.readLong();
            this.ytgMq = parcel.readString();
            this.lw3QOa = parcel.readString();
            this.qLTwSRg = parcel.readString();
            this.kEFka3 = parcel.readString();
        }
        this.nhkrxQ = parcel != null ? parcel.readString() : null;
    }
}
