package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzyb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzyb> CREATOR = new NnlU3j2H();
    public final zzxr bBHqyf;
    public final zzxt cOkM2;
    public final zzxv ca3iT;
    public final zzxy dNE3s;
    public final int fdmP9GD;
    public final String gmzPK;
    public final zzya i2VlO;
    public final int njNibPNp;
    public final zzxx pz7TsV;
    public final String vo5p9AUA;
    public final zzxu vskcqLTQ;
    public final Point[] xINpNt2d;
    public final zzxs xnFvJEz;
    public final byte[] zYD7SXW6;
    public final zzxz zigsCJW;

    public zzyb(int i10, String str, String str2, byte[] bArr, Point[] pointArr, int i11, zzxu zzxuVar, zzxx zzxxVar, zzxy zzxyVar, zzya zzyaVar, zzxz zzxzVar, zzxv zzxvVar, zzxr zzxrVar, zzxs zzxsVar, zzxt zzxtVar) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        this.zYD7SXW6 = bArr;
        this.xINpNt2d = pointArr;
        this.fdmP9GD = i11;
        this.vskcqLTQ = zzxuVar;
        this.pz7TsV = zzxxVar;
        this.dNE3s = zzxyVar;
        this.i2VlO = zzyaVar;
        this.zigsCJW = zzxzVar;
        this.ca3iT = zzxvVar;
        this.bBHqyf = zzxrVar;
        this.xnFvJEz = zzxsVar;
        this.cOkM2 = zzxtVar;
    }

    public final Point[] egsKh() {
        return this.xINpNt2d;
    }

    public final int q1ORKN() {
        return this.fdmP9GD;
    }

    public final int qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.dUI84(parcel, 4, this.zYD7SXW6, false);
        yp21t1.AAnYcst.wtGiK9b(parcel, 5, this.xINpNt2d, i10, false);
        yp21t1.AAnYcst.yxejkub(parcel, 6, this.fdmP9GD);
        yp21t1.AAnYcst.c1pvtY(parcel, 7, this.vskcqLTQ, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 8, this.pz7TsV, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 9, this.dNE3s, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 10, this.i2VlO, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 11, this.zigsCJW, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 12, this.ca3iT, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 13, this.bBHqyf, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 14, this.xnFvJEz, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 15, this.cOkM2, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final String yxejkub() {
        return this.gmzPK;
    }
}
