package com.google.mlkit.vision.common.internal;

import J0.JQAVH;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class VisionImageMetadataParcel extends AbstractSafeParcelable {
    public static final Parcelable.Creator<VisionImageMetadataParcel> CREATOR = new JQAVH();
    public final long gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    public VisionImageMetadataParcel(int i10, int i11, int i12, long j10, int i13) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.xINpNt2d = i12;
        this.gmzPK = j10;
        this.zYD7SXW6 = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        AAnYcst.yxejkub(parcel, 3, this.xINpNt2d);
        AAnYcst.oyaOvpOs(parcel, 4, this.gmzPK);
        AAnYcst.yxejkub(parcel, 5, this.zYD7SXW6);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
