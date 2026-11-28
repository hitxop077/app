package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import ngz1rm.U080F;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PointOfInterest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PointOfInterest> CREATOR = new U080F();
    public final String gmzPK;
    public final LatLng njNibPNp;
    public final String vo5p9AUA;

    public PointOfInterest(LatLng latLng, String str, String str2) {
        this.njNibPNp = latLng;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 2, this.njNibPNp, i10, false);
        AAnYcst.mK94T(parcel, 3, this.vo5p9AUA, false);
        AAnYcst.mK94T(parcel, 4, this.gmzPK, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
