package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import mo6arccs.MY3jR;
import pdtz1zs.QChIE25g;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class VastAdsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<VastAdsRequest> CREATOR = new QChIE25g();
    public final String njNibPNp;
    public final String vo5p9AUA;

    public VastAdsRequest(String str, String str2) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VastAdsRequest)) {
            return false;
        }
        VastAdsRequest vastAdsRequest = (VastAdsRequest) obj;
        return MY3jR.osx7Pl0E(this.njNibPNp, vastAdsRequest.njNibPNp) && MY3jR.osx7Pl0E(this.vo5p9AUA, vastAdsRequest.vo5p9AUA);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA);
    }

    public String q1ORKN() {
        return this.vo5p9AUA;
    }

    public String qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, qLLw0g(), false);
        AAnYcst.mK94T(parcel, 3, q1ORKN(), false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
