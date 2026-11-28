package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import ngz1rm.LksRT6;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class StyleSpan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StyleSpan> CREATOR = new LksRT6();
    public final StrokeStyle njNibPNp;
    public final double vo5p9AUA;

    public StyleSpan(StrokeStyle strokeStyle, double d10) {
        if (d10 <= 0.0d) {
            throw new IllegalArgumentException("A style must be applied to some segments on a polyline.");
        }
        this.njNibPNp = strokeStyle;
        this.vo5p9AUA = d10;
    }

    public StrokeStyle q1ORKN() {
        return this.njNibPNp;
    }

    public double qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 2, q1ORKN(), i10, false);
        AAnYcst.rjljd6i(parcel, 3, qLLw0g());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
