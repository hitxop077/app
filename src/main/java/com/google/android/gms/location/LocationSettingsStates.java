package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import g2e9ul.Gyx10a;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LocationSettingsStates extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LocationSettingsStates> CREATOR = new Gyx10a();
    public final boolean fdmP9GD;
    public final boolean gmzPK;
    public final boolean njNibPNp;
    public final boolean vo5p9AUA;
    public final boolean xINpNt2d;
    public final boolean zYD7SXW6;

    public LocationSettingsStates(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.njNibPNp = z10;
        this.vo5p9AUA = z11;
        this.gmzPK = z12;
        this.zYD7SXW6 = z13;
        this.xINpNt2d = z14;
        this.fdmP9GD = z15;
    }

    public boolean egsKh() {
        return this.njNibPNp;
    }

    public boolean fIz14cTt() {
        return this.xINpNt2d;
    }

    public boolean q1ORKN() {
        return this.gmzPK;
    }

    public boolean qLLw0g() {
        return this.fdmP9GD;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.eLbhX59K(parcel, 1, egsKh());
        AAnYcst.eLbhX59K(parcel, 2, zlPyDfl());
        AAnYcst.eLbhX59K(parcel, 3, q1ORKN());
        AAnYcst.eLbhX59K(parcel, 4, yxejkub());
        AAnYcst.eLbhX59K(parcel, 5, fIz14cTt());
        AAnYcst.eLbhX59K(parcel, 6, qLLw0g());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public boolean yxejkub() {
        return this.zYD7SXW6;
    }

    public boolean zlPyDfl() {
        return this.vo5p9AUA;
    }
}
