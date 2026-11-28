package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import bcbyb2.XbU7b;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzaf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaf> CREATOR = new XbU7b();
    public zzbh dNE3s;
    public String fdmP9GD;
    public zzok gmzPK;
    public long i2VlO;
    public String njNibPNp;
    public long pz7TsV;
    public String vo5p9AUA;
    public zzbh vskcqLTQ;
    public boolean xINpNt2d;
    public long zYD7SXW6;
    public zzbh zigsCJW;

    public zzaf(zzaf zzafVar) {
        VVpVRy.uTIfLNK0(zzafVar);
        this.njNibPNp = zzafVar.njNibPNp;
        this.vo5p9AUA = zzafVar.vo5p9AUA;
        this.gmzPK = zzafVar.gmzPK;
        this.zYD7SXW6 = zzafVar.zYD7SXW6;
        this.xINpNt2d = zzafVar.xINpNt2d;
        this.fdmP9GD = zzafVar.fdmP9GD;
        this.vskcqLTQ = zzafVar.vskcqLTQ;
        this.pz7TsV = zzafVar.pz7TsV;
        this.dNE3s = zzafVar.dNE3s;
        this.i2VlO = zzafVar.i2VlO;
        this.zigsCJW = zzafVar.zigsCJW;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, this.njNibPNp, false);
        AAnYcst.mK94T(parcel, 3, this.vo5p9AUA, false);
        AAnYcst.c1pvtY(parcel, 4, this.gmzPK, i10, false);
        AAnYcst.oyaOvpOs(parcel, 5, this.zYD7SXW6);
        AAnYcst.eLbhX59K(parcel, 6, this.xINpNt2d);
        AAnYcst.mK94T(parcel, 7, this.fdmP9GD, false);
        AAnYcst.c1pvtY(parcel, 8, this.vskcqLTQ, i10, false);
        AAnYcst.oyaOvpOs(parcel, 9, this.pz7TsV);
        AAnYcst.c1pvtY(parcel, 10, this.dNE3s, i10, false);
        AAnYcst.oyaOvpOs(parcel, 11, this.i2VlO);
        AAnYcst.c1pvtY(parcel, 12, this.zigsCJW, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public zzaf(String str, String str2, zzok zzokVar, long j10, boolean z10, String str3, zzbh zzbhVar, long j11, zzbh zzbhVar2, long j12, zzbh zzbhVar3) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = zzokVar;
        this.zYD7SXW6 = j10;
        this.xINpNt2d = z10;
        this.fdmP9GD = str3;
        this.vskcqLTQ = zzbhVar;
        this.pz7TsV = j11;
        this.dNE3s = zzbhVar2;
        this.i2VlO = j12;
        this.zigsCJW = zzbhVar3;
    }
}
