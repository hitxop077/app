package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new O5Z56VT6();
    public final int fdmP9GD;
    public final int gmzPK;
    public final int njNibPNp;
    public final String pz7TsV;
    public final int vo5p9AUA;
    public final boolean vskcqLTQ;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    public zzan(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, String str) {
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
        int i11 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, i11);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.yxejkub(parcel, 4, this.zYD7SXW6);
        yp21t1.AAnYcst.yxejkub(parcel, 5, this.xINpNt2d);
        yp21t1.AAnYcst.yxejkub(parcel, 6, this.fdmP9GD);
        yp21t1.AAnYcst.eLbhX59K(parcel, 7, this.vskcqLTQ);
        yp21t1.AAnYcst.mK94T(parcel, 8, this.pz7TsV, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
