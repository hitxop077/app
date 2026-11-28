package com.google.android.gms.cast.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import mo6arccs.LNd998w;
import mo6arccs.MY3jR;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zza extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zza> CREATOR = new LNd998w();
    public final String njNibPNp;

    public zza(String str) {
        this.njNibPNp = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zza) {
            return MY3jR.osx7Pl0E(this.njNibPNp, ((zza) obj).njNibPNp);
        }
        return false;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, this.njNibPNp, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
