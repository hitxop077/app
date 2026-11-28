package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzl> CREATOR = new VAi7Yi();
    public final boolean dNE3s;
    public final float fdmP9GD;
    public final zzf gmzPK;
    public final int i2VlO;
    public final zzr[] njNibPNp;
    public final int pz7TsV;
    public final zzf vo5p9AUA;
    public final String vskcqLTQ;
    public final String xINpNt2d;
    public final zzf zYD7SXW6;
    public final int zigsCJW;

    public zzl(zzr[] zzrVarArr, zzf zzfVar, zzf zzfVar2, zzf zzfVar3, String str, float f10, String str2, int i10, boolean z10, int i11, int i12) {
        this.njNibPNp = zzrVarArr;
        this.vo5p9AUA = zzfVar;
        this.gmzPK = zzfVar2;
        this.zYD7SXW6 = zzfVar3;
        this.xINpNt2d = str;
        this.fdmP9GD = f10;
        this.vskcqLTQ = str2;
        this.pz7TsV = i10;
        this.dNE3s = z10;
        this.i2VlO = i11;
        this.zigsCJW = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        zzr[] zzrVarArr = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.wtGiK9b(parcel, 2, zzrVarArr, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, this.vo5p9AUA, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 4, this.gmzPK, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 5, this.zYD7SXW6, i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 6, this.xINpNt2d, false);
        yp21t1.AAnYcst.qLLw0g(parcel, 7, this.fdmP9GD);
        yp21t1.AAnYcst.mK94T(parcel, 8, this.vskcqLTQ, false);
        yp21t1.AAnYcst.yxejkub(parcel, 9, this.pz7TsV);
        yp21t1.AAnYcst.eLbhX59K(parcel, 10, this.dNE3s);
        yp21t1.AAnYcst.yxejkub(parcel, 11, this.i2VlO);
        yp21t1.AAnYcst.yxejkub(parcel, 12, this.zigsCJW);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
