package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new FeF6us();
    public zzj fdmP9GD;
    public String gmzPK;
    public String njNibPNp;
    public String vo5p9AUA;
    public zzj vskcqLTQ;
    public String xINpNt2d;
    public String zYD7SXW6;

    public zzk(String str, String str2, String str3, String str4, String str5, zzj zzjVar, zzj zzjVar2) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
        this.zYD7SXW6 = str4;
        this.xINpNt2d = str5;
        this.fdmP9GD = zzjVar;
        this.vskcqLTQ = zzjVar2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.njNibPNp, false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.vo5p9AUA, false);
        yp21t1.AAnYcst.mK94T(parcel, 4, this.gmzPK, false);
        yp21t1.AAnYcst.mK94T(parcel, 5, this.zYD7SXW6, false);
        yp21t1.AAnYcst.mK94T(parcel, 6, this.xINpNt2d, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 7, this.fdmP9GD, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 8, this.vskcqLTQ, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
