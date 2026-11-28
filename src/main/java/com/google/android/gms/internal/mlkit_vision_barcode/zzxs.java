package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzxs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxs> CREATOR = new JO7H6w();
    public final String[] fdmP9GD;
    public final String gmzPK;
    public final zzxw njNibPNp;
    public final String vo5p9AUA;
    public final zzxp[] vskcqLTQ;
    public final zzxu[] xINpNt2d;
    public final zzxx[] zYD7SXW6;

    public zzxs(zzxw zzxwVar, String str, String str2, zzxx[] zzxxVarArr, zzxu[] zzxuVarArr, String[] strArr, zzxp[] zzxpVarArr) {
        this.njNibPNp = zzxwVar;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        this.zYD7SXW6 = zzxxVarArr;
        this.xINpNt2d = zzxuVarArr;
        this.fdmP9GD = strArr;
        this.vskcqLTQ = zzxpVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, this.njNibPNp, i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.wtGiK9b(parcel, 4, this.zYD7SXW6, i10, false);
        yp21t1.AAnYcst.wtGiK9b(parcel, 5, this.xINpNt2d, i10, false);
        yp21t1.AAnYcst.eTQUrp(parcel, 6, this.fdmP9GD, false);
        yp21t1.AAnYcst.wtGiK9b(parcel, 7, this.vskcqLTQ, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
