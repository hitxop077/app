package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new LRxkbC();
    public final String fdmP9GD;
    public final zzf gmzPK;
    public final zzn[] njNibPNp;
    public final zzf vo5p9AUA;
    public final boolean vskcqLTQ;
    public final float xINpNt2d;
    public final String zYD7SXW6;

    public zzr(zzn[] zznVarArr, zzf zzfVar, zzf zzfVar2, String str, float f10, String str2, boolean z10) {
        this.njNibPNp = zznVarArr;
        this.vo5p9AUA = zzfVar;
        this.gmzPK = zzfVar2;
        this.zYD7SXW6 = str;
        this.xINpNt2d = f10;
        this.fdmP9GD = str2;
        this.vskcqLTQ = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        zzn[] zznVarArr = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.wtGiK9b(parcel, 2, zznVarArr, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, this.vo5p9AUA, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 4, this.gmzPK, i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 5, this.zYD7SXW6, false);
        yp21t1.AAnYcst.qLLw0g(parcel, 6, this.xINpNt2d);
        yp21t1.AAnYcst.mK94T(parcel, 7, this.fdmP9GD, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 8, this.vskcqLTQ);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
