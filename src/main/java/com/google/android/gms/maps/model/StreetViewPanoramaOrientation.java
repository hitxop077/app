package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import ngz1rm.Jg4Z0Io9;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class StreetViewPanoramaOrientation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaOrientation> CREATOR = new Jg4Z0Io9();
    public final float njNibPNp;
    public final float vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public float aXYSYCVY;
        public float eszJ2B0a;

        public StreetViewPanoramaOrientation aXYSYCVY() {
            return new StreetViewPanoramaOrientation(this.aXYSYCVY, this.eszJ2B0a);
        }

        public MY3jR eLbhX59K(float f10) {
            this.aXYSYCVY = f10;
            return this;
        }

        public MY3jR eszJ2B0a(float f10) {
            this.eszJ2B0a = f10;
            return this;
        }
    }

    public StreetViewPanoramaOrientation(float f10, float f11) {
        boolean z10 = false;
        if (f10 >= -90.0f && f10 <= 90.0f) {
            z10 = true;
        }
        VVpVRy.aXYSYCVY(z10, "Tilt needs to be between -90 and 90 inclusive: " + f10);
        this.njNibPNp = f10 + 0.0f;
        this.vo5p9AUA = (((double) f11) <= 0.0d ? (f11 % 360.0f) + 360.0f : f11) % 360.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaOrientation)) {
            return false;
        }
        StreetViewPanoramaOrientation streetViewPanoramaOrientation = (StreetViewPanoramaOrientation) obj;
        return Float.floatToIntBits(this.njNibPNp) == Float.floatToIntBits(streetViewPanoramaOrientation.njNibPNp) && Float.floatToIntBits(this.vo5p9AUA) == Float.floatToIntBits(streetViewPanoramaOrientation.vo5p9AUA);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Float.valueOf(this.njNibPNp), Float.valueOf(this.vo5p9AUA));
    }

    public String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("tilt", Float.valueOf(this.njNibPNp)).eszJ2B0a("bearing", Float.valueOf(this.vo5p9AUA)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.qLLw0g(parcel, 2, this.njNibPNp);
        AAnYcst.qLLw0g(parcel, 3, this.vo5p9AUA);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
