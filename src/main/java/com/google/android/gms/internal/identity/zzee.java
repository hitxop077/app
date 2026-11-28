package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import g2e9ul.FsJiNjAN;
import g2e9ul.ZTkvew3;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzee extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzee> CREATOR = new BgOcqi();
    public final IBinder gmzPK;
    public final int njNibPNp;
    public final IBinder vo5p9AUA;
    public final String xINpNt2d;
    public final PendingIntent zYD7SXW6;

    public zzee(int i10, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str) {
        this.njNibPNp = i10;
        this.vo5p9AUA = iBinder;
        this.gmzPK = iBinder2;
        this.zYD7SXW6 = pendingIntent;
        this.xINpNt2d = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.os.IBinder, g2e9ul.FsJiNjAN] */
    public static zzee q1ORKN(IInterface iInterface, FsJiNjAN fsJiNjAN, String str) {
        if (iInterface == null) {
            iInterface = null;
        }
        return new zzee(2, iInterface, fsJiNjAN, null, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.os.IBinder, g2e9ul.ZTkvew3] */
    public static zzee qLLw0g(IInterface iInterface, ZTkvew3 zTkvew3, String str) {
        if (iInterface == null) {
            iInterface = null;
        }
        return new zzee(1, iInterface, zTkvew3, null, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzee yxejkub(OhhnIqrf ohhnIqrf) {
        return new zzee(4, null, ohhnIqrf, null, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, i11);
        AAnYcst.uYRSwDm(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.uYRSwDm(parcel, 3, this.gmzPK, false);
        AAnYcst.c1pvtY(parcel, 4, this.zYD7SXW6, i10, false);
        AAnYcst.mK94T(parcel, 6, this.xINpNt2d, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
