package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import ngz1rm.JmXmcSi;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class StreetViewPanoramaLocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaLocation> CREATOR = new JmXmcSi();
    public final String gmzPK;
    public final StreetViewPanoramaLink[] njNibPNp;
    public final LatLng vo5p9AUA;

    public StreetViewPanoramaLocation(StreetViewPanoramaLink[] streetViewPanoramaLinkArr, LatLng latLng, String str) {
        this.njNibPNp = streetViewPanoramaLinkArr;
        this.vo5p9AUA = latLng;
        this.gmzPK = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaLocation)) {
            return false;
        }
        StreetViewPanoramaLocation streetViewPanoramaLocation = (StreetViewPanoramaLocation) obj;
        return this.gmzPK.equals(streetViewPanoramaLocation.gmzPK) && this.vo5p9AUA.equals(streetViewPanoramaLocation.vo5p9AUA);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.vo5p9AUA, this.gmzPK);
    }

    public String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("panoId", this.gmzPK).eszJ2B0a("position", this.vo5p9AUA.toString()).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.wtGiK9b(parcel, 2, this.njNibPNp, i10, false);
        AAnYcst.c1pvtY(parcel, 3, this.vo5p9AUA, i10, false);
        AAnYcst.mK94T(parcel, 4, this.gmzPK, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
