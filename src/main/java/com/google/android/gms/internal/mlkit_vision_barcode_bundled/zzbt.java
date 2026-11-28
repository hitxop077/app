package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzbt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbt> CREATOR = new GMtmhHQ();
    public final boolean gmzPK;
    public final float[] njNibPNp;
    public final int vo5p9AUA;

    public zzbt(float[] fArr, int i10, boolean z10) {
        this.njNibPNp = fArr;
        this.vo5p9AUA = i10;
        this.gmzPK = z10;
    }

    public final boolean q1ORKN() {
        return this.gmzPK;
    }

    public final int qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        float[] fArr = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.q1ORKN(parcel, 1, fArr, false);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.eLbhX59K(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final float[] yxejkub() {
        return this.njNibPNp;
    }
}
