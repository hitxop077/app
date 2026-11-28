package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.Collections;
import java.util.List;
import ugtyy0.HicDZW;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
public final class zzc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzc> CREATOR = new HicDZW();
    public static final List i2VlO = Collections.EMPTY_LIST;
    public final List dNE3s;
    public final String fdmP9GD;
    public final List gmzPK;
    public final String njNibPNp;
    public final String pz7TsV;
    public final String vo5p9AUA;
    public final List vskcqLTQ;
    public final int xINpNt2d;
    public final List zYD7SXW6;

    public zzc(String str, List list, int i10, String str2, List list2, String str3, List list3, String str4, List list4) {
        this.vo5p9AUA = str;
        this.gmzPK = list;
        this.xINpNt2d = i10;
        this.njNibPNp = str2;
        this.zYD7SXW6 = list2;
        this.fdmP9GD = str3;
        this.vskcqLTQ = list3;
        this.pz7TsV = str4;
        this.dNE3s = list4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzc)) {
            return false;
        }
        zzc zzcVar = (zzc) obj;
        return Lx1jI.eszJ2B0a(this.vo5p9AUA, zzcVar.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, zzcVar.gmzPK) && Lx1jI.eszJ2B0a(Integer.valueOf(this.xINpNt2d), Integer.valueOf(zzcVar.xINpNt2d)) && Lx1jI.eszJ2B0a(this.njNibPNp, zzcVar.njNibPNp) && Lx1jI.eszJ2B0a(this.zYD7SXW6, zzcVar.zYD7SXW6) && Lx1jI.eszJ2B0a(this.fdmP9GD, zzcVar.fdmP9GD) && Lx1jI.eszJ2B0a(this.vskcqLTQ, zzcVar.vskcqLTQ) && Lx1jI.eszJ2B0a(this.pz7TsV, zzcVar.pz7TsV) && Lx1jI.eszJ2B0a(this.dNE3s, zzcVar.dNE3s);
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(this.vo5p9AUA, this.gmzPK, Integer.valueOf(this.xINpNt2d), this.njNibPNp, this.zYD7SXW6, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s);
    }

    public final String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("placeId", this.vo5p9AUA).eszJ2B0a("placeTypes", this.gmzPK).eszJ2B0a("fullText", this.njNibPNp).eszJ2B0a("fullTextMatchedSubstrings", this.zYD7SXW6).eszJ2B0a("primaryText", this.fdmP9GD).eszJ2B0a("primaryTextMatchedSubstrings", this.vskcqLTQ).eszJ2B0a("secondaryText", this.pz7TsV).eszJ2B0a("secondaryTextMatchedSubstrings", this.dNE3s).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, this.njNibPNp, false);
        AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.rJCQt16(parcel, 3, this.gmzPK, false);
        AAnYcst.jdF33N(parcel, 4, this.zYD7SXW6, false);
        AAnYcst.yxejkub(parcel, 5, this.xINpNt2d);
        AAnYcst.mK94T(parcel, 6, this.fdmP9GD, false);
        AAnYcst.jdF33N(parcel, 7, this.vskcqLTQ, false);
        AAnYcst.mK94T(parcel, 8, this.pz7TsV, false);
        AAnYcst.jdF33N(parcel, 9, this.dNE3s, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
