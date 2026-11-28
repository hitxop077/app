package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new ImBrzRl2();
    public int fdmP9GD;
    public int gmzPK;
    public int njNibPNp;
    public String pz7TsV;
    public int vo5p9AUA;
    public boolean vskcqLTQ;
    public int xINpNt2d;
    public int zYD7SXW6;

    public zzj(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, String str) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = i13;
        this.xINpNt2d = i14;
        this.fdmP9GD = i15;
        this.vskcqLTQ = z10;
        this.pz7TsV = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.njNibPNp);
        yp21t1.AAnYcst.yxejkub(parcel, 3, this.vo5p9AUA);
        yp21t1.AAnYcst.yxejkub(parcel, 4, this.gmzPK);
        yp21t1.AAnYcst.yxejkub(parcel, 5, this.zYD7SXW6);
        yp21t1.AAnYcst.yxejkub(parcel, 6, this.xINpNt2d);
        yp21t1.AAnYcst.yxejkub(parcel, 7, this.fdmP9GD);
        yp21t1.AAnYcst.eLbhX59K(parcel, 8, this.vskcqLTQ);
        yp21t1.AAnYcst.mK94T(parcel, 9, this.pz7TsV, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
