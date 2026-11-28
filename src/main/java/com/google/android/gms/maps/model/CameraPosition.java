package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import ngz1rm.RFQ3AA8;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CameraPosition extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new RFQ3AA8();
    public final float gmzPK;
    public final LatLng njNibPNp;
    public final float vo5p9AUA;
    public final float zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public float aXYSYCVY;
        public float eLbhX59K;
        public LatLng eszJ2B0a;
        public float zDWsfFRp;

        public CameraPosition aXYSYCVY() {
            return new CameraPosition(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }

        public MY3jR eLbhX59K(LatLng latLng) {
            this.eszJ2B0a = (LatLng) VVpVRy.uYRSwDm(latLng, "location must not be null.");
            return this;
        }

        public MY3jR eszJ2B0a(float f10) {
            this.zDWsfFRp = f10;
            return this;
        }

        public MY3jR ivfTYNl(float f10) {
            this.aXYSYCVY = f10;
            return this;
        }

        public MY3jR zDWsfFRp(float f10) {
            this.eLbhX59K = f10;
            return this;
        }
    }

    public CameraPosition(LatLng latLng, float f10, float f11, float f12) {
        VVpVRy.uYRSwDm(latLng, "camera target must not be null.");
        boolean z10 = false;
        if (f11 >= 0.0f && f11 <= 90.0f) {
            z10 = true;
        }
        VVpVRy.eLbhX59K(z10, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f11));
        this.njNibPNp = latLng;
        this.vo5p9AUA = f10;
        this.gmzPK = f11 + 0.0f;
        this.zYD7SXW6 = (((double) f12) <= 0.0d ? (f12 % 360.0f) + 360.0f : f12) % 360.0f;
    }

    public static MY3jR qLLw0g() {
        return new MY3jR();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.njNibPNp.equals(cameraPosition.njNibPNp) && Float.floatToIntBits(this.vo5p9AUA) == Float.floatToIntBits(cameraPosition.vo5p9AUA) && Float.floatToIntBits(this.gmzPK) == Float.floatToIntBits(cameraPosition.gmzPK) && Float.floatToIntBits(this.zYD7SXW6) == Float.floatToIntBits(cameraPosition.zYD7SXW6);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, Float.valueOf(this.vo5p9AUA), Float.valueOf(this.gmzPK), Float.valueOf(this.zYD7SXW6));
    }

    public String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("target", this.njNibPNp).eszJ2B0a("zoom", Float.valueOf(this.vo5p9AUA)).eszJ2B0a("tilt", Float.valueOf(this.gmzPK)).eszJ2B0a("bearing", Float.valueOf(this.zYD7SXW6)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 2, this.njNibPNp, i10, false);
        AAnYcst.qLLw0g(parcel, 3, this.vo5p9AUA);
        AAnYcst.qLLw0g(parcel, 4, this.gmzPK);
        AAnYcst.qLLw0g(parcel, 5, this.zYD7SXW6);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
