package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import i19vi2zz.AAnYcst;
import i19vi2zz.RFQ3AA8;
import uchv3v.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new ZKBAd();
    public final boolean fdmP9GD;
    public final boolean gmzPK;
    public final String njNibPNp;
    public final boolean vo5p9AUA;
    public final boolean vskcqLTQ;
    public final boolean xINpNt2d;
    public final Context zYD7SXW6;

    public zzp(String str, boolean z10, boolean z11, IBinder iBinder, boolean z12, boolean z13, boolean z14) {
        this.njNibPNp = str;
        this.vo5p9AUA = z10;
        this.gmzPK = z11;
        this.zYD7SXW6 = (Context) RFQ3AA8.jcL6PiUV(AAnYcst.MY3jR.ouycaSm(iBinder));
        this.xINpNt2d = z12;
        this.fdmP9GD = z13;
        this.vskcqLTQ = z14;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, i19vi2zz.AAnYcst] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, str, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.eLbhX59K(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.uYRSwDm(parcel, 4, RFQ3AA8.ahxwvx7(this.zYD7SXW6), false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 5, this.xINpNt2d);
        yp21t1.AAnYcst.eLbhX59K(parcel, 6, this.fdmP9GD);
        yp21t1.AAnYcst.eLbhX59K(parcel, 8, this.vskcqLTQ);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
