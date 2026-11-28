package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MethodInvocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new EY5bX();
    public final int dNE3s;
    public final String fdmP9GD;
    public final int gmzPK;
    public final int njNibPNp;
    public final int pz7TsV;
    public final int vo5p9AUA;
    public final String vskcqLTQ;
    public final long xINpNt2d;
    public final long zYD7SXW6;

    public MethodInvocation(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13, int i14) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = j10;
        this.xINpNt2d = j11;
        this.fdmP9GD = str;
        this.vskcqLTQ = str2;
        this.pz7TsV = i13;
        this.dNE3s = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, i11);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 4, this.zYD7SXW6);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 5, this.xINpNt2d);
        yp21t1.AAnYcst.mK94T(parcel, 6, this.fdmP9GD, false);
        yp21t1.AAnYcst.mK94T(parcel, 7, this.vskcqLTQ, false);
        yp21t1.AAnYcst.yxejkub(parcel, 8, this.pz7TsV);
        yp21t1.AAnYcst.yxejkub(parcel, 9, this.dNE3s);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
