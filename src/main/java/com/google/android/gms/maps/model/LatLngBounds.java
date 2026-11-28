package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import ngz1rm.JQAVH;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LatLngBounds extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new JQAVH();
    public final LatLng njNibPNp;
    public final LatLng vo5p9AUA;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        VVpVRy.uYRSwDm(latLng, "southwest must not be null.");
        VVpVRy.uYRSwDm(latLng2, "northeast must not be null.");
        double d10 = latLng2.njNibPNp;
        double d11 = latLng.njNibPNp;
        VVpVRy.eLbhX59K(d10 >= d11, "southern latitude exceeds northern latitude (%s > %s)", Double.valueOf(d11), Double.valueOf(latLng2.njNibPNp));
        this.njNibPNp = latLng;
        this.vo5p9AUA = latLng2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.njNibPNp.equals(latLngBounds.njNibPNp) && this.vo5p9AUA.equals(latLngBounds.vo5p9AUA);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA);
    }

    public String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("southwest", this.njNibPNp).eszJ2B0a("northeast", this.vo5p9AUA).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 2, this.njNibPNp, i10, false);
        AAnYcst.c1pvtY(parcel, 3, this.vo5p9AUA, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
