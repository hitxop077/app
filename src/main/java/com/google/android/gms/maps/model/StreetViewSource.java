package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import ngz1rm.XR9Xco;
import p497q7.SFMiYa;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class StreetViewSource extends AbstractSafeParcelable {
    public final int njNibPNp;
    public static final Parcelable.Creator<StreetViewSource> CREATOR = new XR9Xco();
    public static final StreetViewSource vo5p9AUA = new StreetViewSource(0);
    public static final StreetViewSource gmzPK = new StreetViewSource(1);

    public StreetViewSource(int i10) {
        this.njNibPNp = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StreetViewSource) && this.njNibPNp == ((StreetViewSource) obj).njNibPNp;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp));
    }

    public String toString() {
        String str;
        int i10 = this.njNibPNp;
        if (i10 != 0) {
            str = i10 != 1 ? String.format("UNKNOWN(%s)", Integer.valueOf(i10)) : "OUTDOOR";
        } else {
            str = SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY;
        }
        return String.format("StreetViewSource:%s", str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 2, this.njNibPNp);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
