package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzl> CREATOR = new Ccdi8Piu();
    public String[] fdmP9GD;
    public String gmzPK;
    public zzp njNibPNp;
    public String vo5p9AUA;
    public zzi[] vskcqLTQ;
    public zzn[] xINpNt2d;
    public zzq[] zYD7SXW6;

    public zzl(zzp zzpVar, String str, String str2, zzq[] zzqVarArr, zzn[] zznVarArr, String[] strArr, zzi[] zziVarArr) {
        this.njNibPNp = zzpVar;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        this.zYD7SXW6 = zzqVarArr;
        this.xINpNt2d = zznVarArr;
        this.fdmP9GD = strArr;
        this.vskcqLTQ = zziVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, this.njNibPNp, i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.vo5p9AUA, false);
        yp21t1.AAnYcst.mK94T(parcel, 4, this.gmzPK, false);
        yp21t1.AAnYcst.wtGiK9b(parcel, 5, this.zYD7SXW6, i10, false);
        yp21t1.AAnYcst.wtGiK9b(parcel, 6, this.xINpNt2d, i10, false);
        yp21t1.AAnYcst.eTQUrp(parcel, 7, this.fdmP9GD, false);
        yp21t1.AAnYcst.wtGiK9b(parcel, 8, this.vskcqLTQ, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
