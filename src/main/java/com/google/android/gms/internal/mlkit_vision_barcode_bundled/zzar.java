package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzar extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzar> CREATOR = new XR9Xco();
    public final String gmzPK;
    public final int njNibPNp;
    public final String vo5p9AUA;
    public final String zYD7SXW6;

    public zzar(int i10, String str, String str2, String str3) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        this.zYD7SXW6 = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, i11);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.mK94T(parcel, 4, this.zYD7SXW6, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
