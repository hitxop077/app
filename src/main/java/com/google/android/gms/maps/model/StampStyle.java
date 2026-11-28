package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import i19vi2zz.AAnYcst;
import ngz1rm.MY3jR;
import ngz1rm.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class StampStyle extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StampStyle> CREATOR = new NUIvmoc();
    public final MY3jR njNibPNp;

    public StampStyle(IBinder iBinder) {
        this.njNibPNp = new MY3jR(AAnYcst.MY3jR.ouycaSm(iBinder));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.uYRSwDm(parcel, 2, this.njNibPNp.eszJ2B0a().asBinder(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
