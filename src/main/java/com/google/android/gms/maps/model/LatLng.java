package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import ngz1rm.Lx1jI;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LatLng extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLng> CREATOR = new Lx1jI();
    public final double njNibPNp;
    public final double vo5p9AUA;

    public LatLng(double d10, double d11) {
        if (d11 < -180.0d || d11 >= 180.0d) {
            this.vo5p9AUA = ((((d11 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d;
        } else {
            this.vo5p9AUA = d11;
        }
        this.njNibPNp = Math.max(-90.0d, Math.min(90.0d, d10));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLng)) {
            return false;
        }
        LatLng latLng = (LatLng) obj;
        return Double.doubleToLongBits(this.njNibPNp) == Double.doubleToLongBits(latLng.njNibPNp) && Double.doubleToLongBits(this.vo5p9AUA) == Double.doubleToLongBits(latLng.vo5p9AUA);
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.njNibPNp);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.vo5p9AUA);
        return ((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
    }

    public String toString() {
        return "lat/lng: (" + this.njNibPNp + "," + this.vo5p9AUA + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.rjljd6i(parcel, 2, this.njNibPNp);
        AAnYcst.rjljd6i(parcel, 3, this.vo5p9AUA);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
