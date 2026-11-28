package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import ngz1rm.AAnYcst;
import ngz1rm.N1vNRFSd;
import qizah8z.LNd998w;
import qizah8z.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class TileOverlayOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TileOverlayOptions> CREATOR = new N1vNRFSd();
    public float fdmP9GD;
    public boolean gmzPK;
    public LNd998w njNibPNp;
    public AAnYcst vo5p9AUA;
    public boolean xINpNt2d;
    public float zYD7SXW6;

    public TileOverlayOptions(IBinder iBinder, boolean z10, float f10, boolean z11, float f11) {
        this.gmzPK = true;
        this.xINpNt2d = true;
        this.fdmP9GD = 0.0f;
        LNd998w lNd998wM8rcW6 = RFQ3AA8.m8rcW6(iBinder);
        this.njNibPNp = lNd998wM8rcW6;
        this.vo5p9AUA = lNd998wM8rcW6 == null ? null : new ngz1rm.LNd998w(this);
        this.gmzPK = z10;
        this.zYD7SXW6 = f10;
        this.xINpNt2d = z11;
        this.fdmP9GD = f11;
    }

    public boolean egsKh() {
        return this.gmzPK;
    }

    public float q1ORKN() {
        return this.fdmP9GD;
    }

    public boolean qLLw0g() {
        return this.xINpNt2d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        LNd998w lNd998w = this.njNibPNp;
        yp21t1.AAnYcst.uYRSwDm(parcel, 2, lNd998w == null ? null : lNd998w.asBinder(), false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 3, egsKh());
        yp21t1.AAnYcst.qLLw0g(parcel, 4, yxejkub());
        yp21t1.AAnYcst.eLbhX59K(parcel, 5, qLLw0g());
        yp21t1.AAnYcst.qLLw0g(parcel, 6, q1ORKN());
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public float yxejkub() {
        return this.zYD7SXW6;
    }
}
