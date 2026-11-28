package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new IeqQhX();
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final float xINpNt2d;
    public final int zYD7SXW6;

    public zzf(int i10, int i11, int i12, int i13, float f10) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = i13;
        this.xINpNt2d = f10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 2, i11);
        yp21t1.AAnYcst.yxejkub(parcel, 3, this.vo5p9AUA);
        yp21t1.AAnYcst.yxejkub(parcel, 4, this.gmzPK);
        yp21t1.AAnYcst.yxejkub(parcel, 5, this.zYD7SXW6);
        yp21t1.AAnYcst.qLLw0g(parcel, 6, this.xINpNt2d);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
