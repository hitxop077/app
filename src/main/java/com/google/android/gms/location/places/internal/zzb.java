package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import ugtyy0.W7Cnq5;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
public final class zzb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new W7Cnq5();
    public final int njNibPNp;
    public final int vo5p9AUA;

    public zzb(int i10, int i11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzb)) {
            return false;
        }
        zzb zzbVar = (zzb) obj;
        return Lx1jI.eszJ2B0a(Integer.valueOf(this.njNibPNp), Integer.valueOf(zzbVar.njNibPNp)) && Lx1jI.eszJ2B0a(Integer.valueOf(this.vo5p9AUA), Integer.valueOf(zzbVar.vo5p9AUA));
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), Integer.valueOf(this.vo5p9AUA));
    }

    public final String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("offset", Integer.valueOf(this.njNibPNp)).eszJ2B0a("length", Integer.valueOf(this.vo5p9AUA)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
