package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import g2e9ul.BgOcqi;
import g2e9ul.ECK8f;
import g2e9ul.FsJiNjAN;
import g2e9ul.ZTkvew3;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class zzei extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzei> CREATOR = new Kuh1mAB7();
    public final Wg91SLQ fdmP9GD;
    public final ZTkvew3 gmzPK;
    public final int njNibPNp;
    public final zzeg vo5p9AUA;
    public final String vskcqLTQ;
    public final PendingIntent xINpNt2d;
    public final FsJiNjAN zYD7SXW6;

    public zzei(int i10, zzeg zzegVar, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        this.njNibPNp = i10;
        this.vo5p9AUA = zzegVar;
        Wg91SLQ bcXKTU = null;
        this.gmzPK = iBinder != null ? ECK8f.ouycaSm(iBinder) : null;
        this.xINpNt2d = pendingIntent;
        this.zYD7SXW6 = iBinder2 != null ? BgOcqi.ouycaSm(iBinder2) : null;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            bcXKTU = iInterfaceQueryLocalInterface instanceof Wg91SLQ ? (Wg91SLQ) iInterfaceQueryLocalInterface : new BcXKTU(iBinder3);
        }
        this.fdmP9GD = bcXKTU;
        this.vskcqLTQ = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, i11);
        AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        ZTkvew3 zTkvew3 = this.gmzPK;
        AAnYcst.uYRSwDm(parcel, 3, zTkvew3 == null ? null : zTkvew3.asBinder(), false);
        AAnYcst.c1pvtY(parcel, 4, this.xINpNt2d, i10, false);
        FsJiNjAN fsJiNjAN = this.zYD7SXW6;
        AAnYcst.uYRSwDm(parcel, 5, fsJiNjAN == null ? null : fsJiNjAN.asBinder(), false);
        Wg91SLQ wg91SLQ = this.fdmP9GD;
        AAnYcst.uYRSwDm(parcel, 6, wg91SLQ != null ? wg91SLQ.asBinder() : null, false);
        AAnYcst.mK94T(parcel, 8, this.vskcqLTQ, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
