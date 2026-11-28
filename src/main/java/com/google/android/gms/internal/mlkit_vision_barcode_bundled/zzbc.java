package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzbc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbc> CREATOR = new Gyx10a();
    public final boolean gmzPK = true;
    public final zzbt njNibPNp;
    public final zzbv vo5p9AUA;
    public final boolean zYD7SXW6;

    public zzbc(zzbt zzbtVar, zzbv zzbvVar, boolean z10, boolean z11) {
        this.njNibPNp = zzbtVar;
        this.vo5p9AUA = zzbvVar;
        this.zYD7SXW6 = z11;
    }

    public final boolean q1ORKN() {
        return this.zYD7SXW6;
    }

    public final zzbt qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, this.njNibPNp, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.eLbhX59K(parcel, 4, this.zYD7SXW6);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
