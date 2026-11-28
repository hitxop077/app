package com.paytmbank.ppssdk;

import M8.O5Z56VT6;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class C2 implements Parcelable {
    public static final Parcelable.Creator<C2> CREATOR = new O5Z56VT6();
    public final BankPPSSourceVertical bBHqyf;
    public final Pair ca3iT;
    public final String dNE3s;
    public final String fdmP9GD;
    public final Uri gmzPK;
    public final boolean i2VlO;
    public final String njNibPNp;
    public final String pz7TsV;
    public final String vo5p9AUA;
    public final String vskcqLTQ;
    public final String xINpNt2d;
    public final Uri zYD7SXW6;
    public final boolean zigsCJW;

    public C2(String str, String str2, Uri uri, Uri uri2, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, Pair pair, BankPPSSourceVertical bankPPSSourceVertical) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = uri;
        this.zYD7SXW6 = uri2;
        this.xINpNt2d = str3;
        this.fdmP9GD = str4;
        this.vskcqLTQ = str5;
        this.pz7TsV = str6;
        this.dNE3s = str7;
        this.i2VlO = z10;
        this.zigsCJW = z11;
        this.ca3iT = pair;
        this.bBHqyf = bankPPSSourceVertical;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2)) {
            return false;
        }
        C2 c10 = (C2) obj;
        return Intrinsics.areEqual(this.njNibPNp, c10.njNibPNp) && Intrinsics.areEqual(this.vo5p9AUA, c10.vo5p9AUA) && Intrinsics.areEqual(this.gmzPK, c10.gmzPK) && Intrinsics.areEqual(this.zYD7SXW6, c10.zYD7SXW6) && Intrinsics.areEqual(this.xINpNt2d, c10.xINpNt2d) && Intrinsics.areEqual(this.fdmP9GD, c10.fdmP9GD) && Intrinsics.areEqual(this.vskcqLTQ, c10.vskcqLTQ) && Intrinsics.areEqual(this.pz7TsV, c10.pz7TsV) && Intrinsics.areEqual(this.dNE3s, c10.dNE3s) && this.i2VlO == c10.i2VlO && this.zigsCJW == c10.zigsCJW && Intrinsics.areEqual(this.ca3iT, c10.ca3iT) && this.bBHqyf == c10.bBHqyf;
    }

    public final int hashCode() {
        String str = this.njNibPNp;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.vo5p9AUA;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Uri uri = this.gmzPK;
        int iHashCode3 = (iHashCode2 + (uri == null ? 0 : uri.hashCode())) * 31;
        Uri uri2 = this.zYD7SXW6;
        int iHashCode4 = (iHashCode3 + (uri2 == null ? 0 : uri2.hashCode())) * 31;
        String str3 = this.xINpNt2d;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fdmP9GD;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.vskcqLTQ;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.pz7TsV;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.dNE3s;
        int iHashCode9 = (Boolean.hashCode(this.zigsCJW) + ((Boolean.hashCode(this.i2VlO) + ((iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31)) * 31)) * 31;
        Pair pair = this.ca3iT;
        int iHashCode10 = (iHashCode9 + (pair == null ? 0 : pair.hashCode())) * 31;
        BankPPSSourceVertical bankPPSSourceVertical = this.bBHqyf;
        return iHashCode10 + (bankPPSSourceVertical != null ? bankPPSSourceVertical.hashCode() : 0);
    }

    public final String toString() {
        return "BankPPSShareMediaFlowModel(userName=" + this.njNibPNp + ", userPhone=" + this.vo5p9AUA + ", shareBitmapUri=" + this.gmzPK + ", originalBitmapUri=" + this.zYD7SXW6 + ", profileImgUrl=" + this.xINpNt2d + ", profileImgBgColor=" + this.fdmP9GD + ", shareableMsg=" + this.vskcqLTQ + ", chooserTitle=" + this.pz7TsV + ", chooserSubject=" + this.dNE3s + ", isSelfTransfer=" + this.i2VlO + ", isNormalFlow=" + this.zigsCJW + ", statusAndError=" + this.ca3iT + ", bankPPSSourceVertical=" + this.bBHqyf + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.njNibPNp);
        dest.writeString(this.vo5p9AUA);
        dest.writeParcelable(this.gmzPK, i10);
        dest.writeParcelable(this.zYD7SXW6, i10);
        dest.writeString(this.xINpNt2d);
        dest.writeString(this.fdmP9GD);
        dest.writeString(this.vskcqLTQ);
        dest.writeString(this.pz7TsV);
        dest.writeString(this.dNE3s);
        dest.writeInt(this.i2VlO ? 1 : 0);
        dest.writeInt(this.zigsCJW ? 1 : 0);
        dest.writeSerializable(this.ca3iT);
        BankPPSSourceVertical bankPPSSourceVertical = this.bBHqyf;
        if (bankPPSSourceVertical == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSSourceVertical.writeToParcel(dest, i10);
        }
    }
}
