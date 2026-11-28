package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzat extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzat> CREATOR = new EY5bX();
    public final String fdmP9GD;
    public final String gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;
    public final String vskcqLTQ;
    public final String xINpNt2d;
    public final String zYD7SXW6;

    public zzat(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
        this.zYD7SXW6 = str4;
        this.xINpNt2d = str5;
        this.fdmP9GD = str6;
        this.vskcqLTQ = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, str, false);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.mK94T(parcel, 4, this.zYD7SXW6, false);
        yp21t1.AAnYcst.mK94T(parcel, 5, this.xINpNt2d, false);
        yp21t1.AAnYcst.mK94T(parcel, 6, this.fdmP9GD, false);
        yp21t1.AAnYcst.mK94T(parcel, 7, this.vskcqLTQ, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
