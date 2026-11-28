package com.google.android.gms.internal.identity;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import g2e9ul.QLaNltKD;
import g2e9ul.YcaGN;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new ROakya();
    public final YcaGN gmzPK;
    public final int njNibPNp;
    public final zzh vo5p9AUA;
    public final Wg91SLQ zYD7SXW6;

    public zzj(int i10, zzh zzhVar, IBinder iBinder, IBinder iBinder2) {
        this.njNibPNp = i10;
        this.vo5p9AUA = zzhVar;
        Wg91SLQ bcXKTU = null;
        this.gmzPK = iBinder == null ? null : QLaNltKD.ouycaSm(iBinder);
        if (iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            bcXKTU = iInterfaceQueryLocalInterface instanceof Wg91SLQ ? (Wg91SLQ) iInterfaceQueryLocalInterface : new BcXKTU(iBinder2);
        }
        this.zYD7SXW6 = bcXKTU;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        YcaGN ycaGN = this.gmzPK;
        AAnYcst.uYRSwDm(parcel, 3, ycaGN == null ? null : ycaGN.asBinder(), false);
        Wg91SLQ wg91SLQ = this.zYD7SXW6;
        AAnYcst.uYRSwDm(parcel, 4, wg91SLQ != null ? wg91SLQ.asBinder() : null, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
