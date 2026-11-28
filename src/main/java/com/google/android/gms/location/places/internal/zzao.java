package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import ugtyy0.Lx1jI;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
public final class zzao extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzao> CREATOR = new Lx1jI();
    public final int njNibPNp;
    public final int vo5p9AUA;

    public zzao(int i10, int i11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
