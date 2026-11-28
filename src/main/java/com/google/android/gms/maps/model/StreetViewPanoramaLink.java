package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import ngz1rm.AXWzg4r;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class StreetViewPanoramaLink extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaLink> CREATOR = new AXWzg4r();
    public final String njNibPNp;
    public final float vo5p9AUA;

    public StreetViewPanoramaLink(String str, float f10) {
        this.njNibPNp = str;
        this.vo5p9AUA = (((double) f10) <= 0.0d ? (f10 % 360.0f) + 360.0f : f10) % 360.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaLink)) {
            return false;
        }
        StreetViewPanoramaLink streetViewPanoramaLink = (StreetViewPanoramaLink) obj;
        return this.njNibPNp.equals(streetViewPanoramaLink.njNibPNp) && Float.floatToIntBits(this.vo5p9AUA) == Float.floatToIntBits(streetViewPanoramaLink.vo5p9AUA);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, Float.valueOf(this.vo5p9AUA));
    }

    public String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("panoId", this.njNibPNp).eszJ2B0a("bearing", Float.valueOf(this.vo5p9AUA)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, this.njNibPNp, false);
        AAnYcst.qLLw0g(parcel, 3, this.vo5p9AUA);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
