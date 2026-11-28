package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzu> CREATOR = new J4GSBH();
    public zzl bBHqyf;
    public byte[] cOkM2;
    public zzk ca3iT;
    public zzt dNE3s;
    public zzn fdmP9GD;
    public String gmzPK;
    public zzs i2VlO;
    public int njNibPNp;
    public zzr pz7TsV;
    public boolean sRtu3PUY;
    public String vo5p9AUA;
    public zzq vskcqLTQ;
    public Point[] xINpNt2d;
    public zzm xnFvJEz;
    public double ytgMq;
    public int zYD7SXW6;
    public zzo zigsCJW;

    public zzu(int i10, String str, String str2, int i11, Point[] pointArr, zzn zznVar, zzq zzqVar, zzr zzrVar, zzt zztVar, zzs zzsVar, zzo zzoVar, zzk zzkVar, zzl zzlVar, zzm zzmVar, byte[] bArr, boolean z10, double d10) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.cOkM2 = bArr;
        this.gmzPK = str2;
        this.zYD7SXW6 = i11;
        this.xINpNt2d = pointArr;
        this.sRtu3PUY = z10;
        this.ytgMq = d10;
        this.fdmP9GD = zznVar;
        this.vskcqLTQ = zzqVar;
        this.pz7TsV = zzrVar;
        this.dNE3s = zztVar;
        this.i2VlO = zzsVar;
        this.zigsCJW = zzoVar;
        this.ca3iT = zzkVar;
        this.bBHqyf = zzlVar;
        this.xnFvJEz = zzmVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.njNibPNp);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.vo5p9AUA, false);
        yp21t1.AAnYcst.mK94T(parcel, 4, this.gmzPK, false);
        yp21t1.AAnYcst.yxejkub(parcel, 5, this.zYD7SXW6);
        yp21t1.AAnYcst.wtGiK9b(parcel, 6, this.xINpNt2d, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 7, this.fdmP9GD, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 8, this.vskcqLTQ, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 9, this.pz7TsV, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 10, this.dNE3s, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 11, this.i2VlO, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 12, this.zigsCJW, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 13, this.ca3iT, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 14, this.bBHqyf, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 15, this.xnFvJEz, i10, false);
        yp21t1.AAnYcst.dUI84(parcel, 16, this.cOkM2, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 17, this.sRtu3PUY);
        yp21t1.AAnYcst.rjljd6i(parcel, 18, this.ytgMq);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
