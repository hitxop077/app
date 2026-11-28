package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new GU39Hcg();
    public int gmzPK;
    public String njNibPNp;
    public String vo5p9AUA;

    public zzt(String str, String str2, int i10) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.njNibPNp, false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.vo5p9AUA, false);
        yp21t1.AAnYcst.yxejkub(parcel, 4, this.gmzPK);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
