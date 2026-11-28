package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.AdRevenueScheme;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.List;
import p3rp13dp.N1vNRFSd;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class AutocompleteFilter extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<AutocompleteFilter> CREATOR = new N1vNRFSd();
    public final List gmzPK;
    public final int njNibPNp;
    public final boolean vo5p9AUA;
    public final int xINpNt2d;
    public final String zYD7SXW6;

    public AutocompleteFilter(int i10, boolean z10, List list, String str) {
        this.njNibPNp = i10;
        this.gmzPK = list;
        this.xINpNt2d = (list == null || list.isEmpty()) ? 0 : ((Integer) list.iterator().next()).intValue();
        this.zYD7SXW6 = str;
        if (i10 <= 0) {
            this.vo5p9AUA = !z10;
        } else {
            this.vo5p9AUA = z10;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutocompleteFilter)) {
            return false;
        }
        AutocompleteFilter autocompleteFilter = (AutocompleteFilter) obj;
        return this.xINpNt2d == autocompleteFilter.xINpNt2d && this.vo5p9AUA == autocompleteFilter.vo5p9AUA && this.zYD7SXW6 == autocompleteFilter.zYD7SXW6;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Boolean.valueOf(this.vo5p9AUA), Integer.valueOf(this.xINpNt2d), this.zYD7SXW6);
    }

    public String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("includeQueryPredictions", Boolean.valueOf(this.vo5p9AUA)).eszJ2B0a("typeFilter", Integer.valueOf(this.xINpNt2d)).eszJ2B0a(AdRevenueScheme.COUNTRY, this.zYD7SXW6).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.eLbhX59K(parcel, 1, this.vo5p9AUA);
        AAnYcst.rJCQt16(parcel, 2, this.gmzPK, false);
        AAnYcst.mK94T(parcel, 3, this.zYD7SXW6, false);
        AAnYcst.yxejkub(parcel, 1000, this.njNibPNp);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
