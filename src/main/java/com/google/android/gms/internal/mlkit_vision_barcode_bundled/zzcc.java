package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzcc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcc> CREATOR = new QChIE25g();
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final long xINpNt2d;
    public final int zYD7SXW6;

    public zzcc(int i10, int i11, int i12, int i13, long j10) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = i13;
        this.xINpNt2d = j10;
    }

    public final int egsKh() {
        return this.vo5p9AUA;
    }

    public final int q1ORKN() {
        return this.njNibPNp;
    }

    public final int qLLw0g() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.yxejkub(parcel, 4, this.zYD7SXW6);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 5, this.xINpNt2d);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final int yxejkub() {
        return this.zYD7SXW6;
    }
}
