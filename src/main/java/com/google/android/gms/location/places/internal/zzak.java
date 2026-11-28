package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import ugtyy0.RFQ3AA8;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
public final class zzak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzak> CREATOR = new RFQ3AA8();
    public final PlaceEntity njNibPNp;
    public final float vo5p9AUA;

    public zzak(PlaceEntity placeEntity, float f10) {
        this.njNibPNp = placeEntity;
        this.vo5p9AUA = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzak)) {
            return false;
        }
        zzak zzakVar = (zzak) obj;
        return this.njNibPNp.equals(zzakVar.njNibPNp) && this.vo5p9AUA == zzakVar.vo5p9AUA;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, Float.valueOf(this.vo5p9AUA));
    }

    public final String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("place", this.njNibPNp).eszJ2B0a("likelihood", Float.valueOf(this.vo5p9AUA)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 1, this.njNibPNp, i10, false);
        AAnYcst.qLLw0g(parcel, 2, this.vo5p9AUA);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
