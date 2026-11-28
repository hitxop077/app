package com.google.android.gms.internal.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import moygfyw.MY3jR;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class zzg extends AbstractSafeParcelable {
    public final String njNibPNp;
    public static final Parcelable.Creator<zzg> CREATOR = new MY3jR();
    public static final zzg vo5p9AUA = new zzg("Home");
    public static final zzg gmzPK = new zzg("Work");

    public zzg(String str) {
        this.njNibPNp = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzg) {
            return Lx1jI.eszJ2B0a(this.njNibPNp, ((zzg) obj).njNibPNp);
        }
        return false;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp);
    }

    public final String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("alias", this.njNibPNp).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, this.njNibPNp, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
