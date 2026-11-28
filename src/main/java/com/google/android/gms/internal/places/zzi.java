package com.google.android.gms.internal.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.List;
import moygfyw.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class zzi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzi> CREATOR = new AAnYcst();
    public final List gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;

    public zzi(String str, String str2, List list) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzi)) {
            return false;
        }
        zzi zziVar = (zzi) obj;
        return this.njNibPNp.equals(zziVar.njNibPNp) && this.vo5p9AUA.equals(zziVar.vo5p9AUA) && this.gmzPK.equals(zziVar.gmzPK);
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
    }

    public final String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("accountName", this.njNibPNp).eszJ2B0a("placeId", this.vo5p9AUA).eszJ2B0a("placeAliases", this.gmzPK).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, this.njNibPNp, false);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.jdF33N(parcel, 6, this.gmzPK, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
