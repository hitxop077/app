package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzah extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzah> CREATOR = new HicDZW();
    public int njNibPNp;
    public boolean vo5p9AUA;

    public zzah() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzah)) {
            return false;
        }
        zzah zzahVar = (zzah) obj;
        return this.njNibPNp == zzahVar.njNibPNp && f5zilcb.Lx1jI.eszJ2B0a(Boolean.valueOf(this.vo5p9AUA), Boolean.valueOf(zzahVar.vo5p9AUA));
    }

    public final int hashCode() {
        return f5zilcb.Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), Boolean.valueOf(this.vo5p9AUA));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.njNibPNp);
        yp21t1.AAnYcst.eLbhX59K(parcel, 3, this.vo5p9AUA);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public zzah(int i10, boolean z10) {
        this.njNibPNp = i10;
        this.vo5p9AUA = z10;
    }
}
