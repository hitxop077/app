package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzxv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxv> CREATOR = new AHV85OS();
    public final double njNibPNp;
    public final double vo5p9AUA;

    public zzxv(double d10, double d11) {
        this.njNibPNp = d10;
        this.vo5p9AUA = d11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.rjljd6i(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.rjljd6i(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
