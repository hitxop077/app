package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import ngz1rm.Bv3FS;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MapStyleOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MapStyleOptions> CREATOR = new Bv3FS();
    public String njNibPNp;

    public MapStyleOptions(String str) {
        VVpVRy.uYRSwDm(str, "json must not be null");
        this.njNibPNp = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, this.njNibPNp, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
