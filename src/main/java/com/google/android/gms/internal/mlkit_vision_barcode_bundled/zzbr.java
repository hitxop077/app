package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzbr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbr> CREATOR = new ItX6BnZf();
    public final boolean gmzPK;
    public final boolean njNibPNp;
    public final byte[] vo5p9AUA;
    public final boolean xINpNt2d;
    public final float zYD7SXW6;

    public zzbr(boolean z10, byte[] bArr, boolean z11, float f10, boolean z12) {
        this.njNibPNp = z10;
        this.vo5p9AUA = bArr;
        this.gmzPK = z11;
        this.zYD7SXW6 = f10;
        this.xINpNt2d = z12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        boolean z10 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.eLbhX59K(parcel, 1, z10);
        yp21t1.AAnYcst.dUI84(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.qLLw0g(parcel, 4, this.zYD7SXW6);
        yp21t1.AAnYcst.eLbhX59K(parcel, 5, this.xINpNt2d);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
