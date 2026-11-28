package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zav> CREATOR = new QChIE25g();
    public final ConnectionResult gmzPK;
    public final int njNibPNp;
    public final IBinder vo5p9AUA;
    public final boolean xINpNt2d;
    public final boolean zYD7SXW6;

    public zav(int i10, IBinder iBinder, ConnectionResult connectionResult, boolean z10, boolean z11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = iBinder;
        this.gmzPK = connectionResult;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = z11;
    }

    public final boolean egsKh() {
        return this.xINpNt2d;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zav)) {
            return false;
        }
        zav zavVar = (zav) obj;
        return this.gmzPK.equals(zavVar.gmzPK) && Lx1jI.eszJ2B0a(q1ORKN(), zavVar.q1ORKN());
    }

    public final AAnYcst q1ORKN() {
        IBinder iBinder = this.vo5p9AUA;
        if (iBinder == null) {
            return null;
        }
        return AAnYcst.MY3jR.ouycaSm(iBinder);
    }

    public final ConnectionResult qLLw0g() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.uYRSwDm(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, this.gmzPK, i10, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 4, this.zYD7SXW6);
        yp21t1.AAnYcst.eLbhX59K(parcel, 5, this.xINpNt2d);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final boolean yxejkub() {
        return this.zYD7SXW6;
    }
}
