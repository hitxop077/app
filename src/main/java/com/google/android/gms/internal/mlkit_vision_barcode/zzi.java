package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzi> CREATOR = new OkJT6HP();
    public int njNibPNp;
    public String[] vo5p9AUA;

    public zzi(int i10, String[] strArr) {
        this.njNibPNp = i10;
        this.vo5p9AUA = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.njNibPNp);
        yp21t1.AAnYcst.eTQUrp(parcel, 3, this.vo5p9AUA, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
