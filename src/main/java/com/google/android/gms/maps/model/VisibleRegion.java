package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import ngz1rm.XbU7b;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VisibleRegion extends AbstractSafeParcelable {
    public static final Parcelable.Creator<VisibleRegion> CREATOR = new XbU7b();
    public final LatLng gmzPK;
    public final LatLng njNibPNp;
    public final LatLng vo5p9AUA;
    public final LatLngBounds xINpNt2d;
    public final LatLng zYD7SXW6;

    public VisibleRegion(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4, LatLngBounds latLngBounds) {
        this.njNibPNp = latLng;
        this.vo5p9AUA = latLng2;
        this.gmzPK = latLng3;
        this.zYD7SXW6 = latLng4;
        this.xINpNt2d = latLngBounds;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisibleRegion)) {
            return false;
        }
        VisibleRegion visibleRegion = (VisibleRegion) obj;
        return this.njNibPNp.equals(visibleRegion.njNibPNp) && this.vo5p9AUA.equals(visibleRegion.vo5p9AUA) && this.gmzPK.equals(visibleRegion.gmzPK) && this.zYD7SXW6.equals(visibleRegion.zYD7SXW6) && this.xINpNt2d.equals(visibleRegion.xINpNt2d);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d);
    }

    public String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("nearLeft", this.njNibPNp).eszJ2B0a("nearRight", this.vo5p9AUA).eszJ2B0a("farLeft", this.gmzPK).eszJ2B0a("farRight", this.zYD7SXW6).eszJ2B0a("latLngBounds", this.xINpNt2d).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 2, this.njNibPNp, i10, false);
        AAnYcst.c1pvtY(parcel, 3, this.vo5p9AUA, i10, false);
        AAnYcst.c1pvtY(parcel, 4, this.gmzPK, i10, false);
        AAnYcst.c1pvtY(parcel, 5, this.zYD7SXW6, i10, false);
        AAnYcst.c1pvtY(parcel, 6, this.xINpNt2d, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
