package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import f5zilcb.Lx1jI;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import p3rp13dp.XbU7b;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class PlaceFilter extends zzb {
    public static final Parcelable.Creator<PlaceFilter> CREATOR = new XbU7b();
    public static final PlaceFilter pz7TsV = new PlaceFilter();
    public final Set fdmP9GD;
    public final List gmzPK;
    public final List njNibPNp;
    public final boolean vo5p9AUA;
    public final Set vskcqLTQ;
    public final Set xINpNt2d;
    public final List zYD7SXW6;

    public PlaceFilter() {
        this(false, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaceFilter)) {
            return false;
        }
        PlaceFilter placeFilter = (PlaceFilter) obj;
        return this.xINpNt2d.equals(placeFilter.xINpNt2d) && this.vo5p9AUA == placeFilter.vo5p9AUA && this.fdmP9GD.equals(placeFilter.fdmP9GD) && this.vskcqLTQ.equals(placeFilter.vskcqLTQ);
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(this.xINpNt2d, Boolean.valueOf(this.vo5p9AUA), this.fdmP9GD, this.vskcqLTQ);
    }

    public final String toString() {
        Lx1jI.MY3jR mY3jRELbhX59K = Lx1jI.eLbhX59K(this);
        if (!this.xINpNt2d.isEmpty()) {
            mY3jRELbhX59K.eszJ2B0a("types", this.xINpNt2d);
        }
        mY3jRELbhX59K.eszJ2B0a("requireOpenNow", Boolean.valueOf(this.vo5p9AUA));
        if (!this.vskcqLTQ.isEmpty()) {
            mY3jRELbhX59K.eszJ2B0a("placeIds", this.vskcqLTQ);
        }
        if (!this.fdmP9GD.isEmpty()) {
            mY3jRELbhX59K.eszJ2B0a("requestedUserDataTypes", this.fdmP9GD);
        }
        return mY3jRELbhX59K.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.rJCQt16(parcel, 1, this.njNibPNp, false);
        AAnYcst.eLbhX59K(parcel, 3, this.vo5p9AUA);
        AAnYcst.jdF33N(parcel, 4, this.gmzPK, false);
        AAnYcst.nyeBEo(parcel, 6, this.zYD7SXW6, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public PlaceFilter(boolean z10, Collection collection) {
        this((Collection) null, z10, collection, (Collection) null);
    }

    public PlaceFilter(Collection collection, boolean z10, Collection collection2, Collection collection3) {
        this(zzb.qLLw0g(null), z10, zzb.qLLw0g(collection2), zzb.qLLw0g(null));
    }

    public PlaceFilter(List list, boolean z10, List list2, List list3) {
        this.njNibPNp = list;
        this.vo5p9AUA = z10;
        this.gmzPK = list3;
        this.zYD7SXW6 = list2;
        this.xINpNt2d = zzb.q1ORKN(list);
        this.fdmP9GD = zzb.q1ORKN(list3);
        this.vskcqLTQ = zzb.q1ORKN(list2);
    }
}
