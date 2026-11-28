package com.google.android.gms.internal.icing;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new JnxaAci();
    public final zzu dNE3s;
    public final String fdmP9GD;
    public final boolean gmzPK;
    public final String njNibPNp;
    public final String pz7TsV;
    public final String vo5p9AUA;
    public final zzm[] vskcqLTQ;
    public final boolean xINpNt2d;
    public final int zYD7SXW6;

    public zzs(String str, String str2, boolean z10, int i10, boolean z11, String str3, zzm[] zzmVarArr, String str4, zzu zzuVar) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = z10;
        this.zYD7SXW6 = i10;
        this.xINpNt2d = z11;
        this.fdmP9GD = str3;
        this.vskcqLTQ = zzmVarArr;
        this.pz7TsV = str4;
        this.dNE3s = zzuVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzs)) {
            return false;
        }
        zzs zzsVar = (zzs) obj;
        return this.gmzPK == zzsVar.gmzPK && this.zYD7SXW6 == zzsVar.zYD7SXW6 && this.xINpNt2d == zzsVar.xINpNt2d && f5zilcb.Lx1jI.eszJ2B0a(this.njNibPNp, zzsVar.njNibPNp) && f5zilcb.Lx1jI.eszJ2B0a(this.vo5p9AUA, zzsVar.vo5p9AUA) && f5zilcb.Lx1jI.eszJ2B0a(this.fdmP9GD, zzsVar.fdmP9GD) && f5zilcb.Lx1jI.eszJ2B0a(this.pz7TsV, zzsVar.pz7TsV) && f5zilcb.Lx1jI.eszJ2B0a(this.dNE3s, zzsVar.dNE3s) && Arrays.equals(this.vskcqLTQ, zzsVar.vskcqLTQ);
    }

    public final int hashCode() {
        return f5zilcb.Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, Boolean.valueOf(this.gmzPK), Integer.valueOf(this.zYD7SXW6), Boolean.valueOf(this.xINpNt2d), this.fdmP9GD, Integer.valueOf(Arrays.hashCode(this.vskcqLTQ)), this.pz7TsV, this.dNE3s);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, this.njNibPNp, false);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.yxejkub(parcel, 4, this.zYD7SXW6);
        yp21t1.AAnYcst.eLbhX59K(parcel, 5, this.xINpNt2d);
        yp21t1.AAnYcst.mK94T(parcel, 6, this.fdmP9GD, false);
        yp21t1.AAnYcst.wtGiK9b(parcel, 7, this.vskcqLTQ, i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 11, this.pz7TsV, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 12, this.dNE3s, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
