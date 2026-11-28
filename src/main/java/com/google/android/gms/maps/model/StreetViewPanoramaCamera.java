package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import ngz1rm.O5Z56VT6;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class StreetViewPanoramaCamera extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaCamera> CREATOR = new O5Z56VT6();
    public final float gmzPK;
    public final float njNibPNp;
    public final float vo5p9AUA;
    public final StreetViewPanoramaOrientation zYD7SXW6;

    public StreetViewPanoramaCamera(float f10, float f11, float f12) {
        boolean z10 = false;
        if (f11 >= -90.0f && f11 <= 90.0f) {
            z10 = true;
        }
        VVpVRy.aXYSYCVY(z10, "Tilt needs to be between -90 and 90 inclusive: " + f11);
        this.njNibPNp = ((double) f10) <= 0.0d ? 0.0f : f10;
        this.vo5p9AUA = 0.0f + f11;
        this.gmzPK = (((double) f12) <= 0.0d ? (f12 % 360.0f) + 360.0f : f12) % 360.0f;
        StreetViewPanoramaOrientation.MY3jR mY3jR = new StreetViewPanoramaOrientation.MY3jR();
        mY3jR.eLbhX59K(f11);
        mY3jR.eszJ2B0a(f12);
        this.zYD7SXW6 = mY3jR.aXYSYCVY();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaCamera)) {
            return false;
        }
        StreetViewPanoramaCamera streetViewPanoramaCamera = (StreetViewPanoramaCamera) obj;
        return Float.floatToIntBits(this.njNibPNp) == Float.floatToIntBits(streetViewPanoramaCamera.njNibPNp) && Float.floatToIntBits(this.vo5p9AUA) == Float.floatToIntBits(streetViewPanoramaCamera.vo5p9AUA) && Float.floatToIntBits(this.gmzPK) == Float.floatToIntBits(streetViewPanoramaCamera.gmzPK);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Float.valueOf(this.njNibPNp), Float.valueOf(this.vo5p9AUA), Float.valueOf(this.gmzPK));
    }

    public String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("zoom", Float.valueOf(this.njNibPNp)).eszJ2B0a("tilt", Float.valueOf(this.vo5p9AUA)).eszJ2B0a("bearing", Float.valueOf(this.gmzPK)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.qLLw0g(parcel, 2, this.njNibPNp);
        AAnYcst.qLLw0g(parcel, 3, this.vo5p9AUA);
        AAnYcst.qLLw0g(parcel, 4, this.gmzPK);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
