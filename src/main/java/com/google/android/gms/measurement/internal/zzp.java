package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import bcbyb2.OS88cG;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import java.util.List;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new OS88cG();
    public final String aunfN;
    public final long bBHqyf;
    public final boolean c7YX1WU9;
    public final boolean cOkM2;
    public final long ca3iT;
    public final boolean dNE3s;
    public final String egwiL;
    public final long fdmP9GD;
    public final String gmzPK;
    public final String gzG2nSGx;
    public final int hPPIn;
    public final long i2VlO;
    public final int jac3rpKK;
    public final List kEFka3;
    public final Boolean lw3QOa;
    public final String lxTJQA;
    public final String nhkrxQ;
    public final String njNibPNp;
    public final boolean pz7TsV;
    public final long qLTwSRg;
    public final boolean sRtu3PUY;
    public final long tEbMphw;
    public final String tsE7SX;
    public final long unpHX;
    public final String vo5p9AUA;
    public final String vskcqLTQ;
    public final String vzUOf;
    public final long xINpNt2d;
    public final int xnFvJEz;
    public final String ytgMq;
    public final String zYD7SXW6;
    public final String zigsCJW;

    public zzp(String str, String str2, String str3, long j10, String str4, long j11, long j12, String str5, boolean z10, boolean z11, String str6, long j13, long j14, int i10, boolean z12, boolean z13, String str7, Boolean bool, long j15, List list, String str8, String str9, String str10, String str11, boolean z14, long j16, int i11, String str12, int i12, long j17, String str13, String str14) {
        VVpVRy.dUI84(str);
        this.njNibPNp = str;
        this.vo5p9AUA = TextUtils.isEmpty(str2) ? null : str2;
        this.gmzPK = str3;
        this.i2VlO = j10;
        this.zYD7SXW6 = str4;
        this.xINpNt2d = j11;
        this.fdmP9GD = j12;
        this.vskcqLTQ = str5;
        this.pz7TsV = z10;
        this.dNE3s = z11;
        this.zigsCJW = str6;
        this.ca3iT = j13;
        this.bBHqyf = j14;
        this.xnFvJEz = i10;
        this.cOkM2 = z12;
        this.sRtu3PUY = z13;
        this.ytgMq = str7;
        this.lw3QOa = bool;
        this.qLTwSRg = j15;
        this.kEFka3 = list;
        this.nhkrxQ = null;
        this.gzG2nSGx = str9;
        this.aunfN = str10;
        this.lxTJQA = str11;
        this.c7YX1WU9 = z14;
        this.unpHX = j16;
        this.jac3rpKK = i11;
        this.egwiL = str12;
        this.hPPIn = i12;
        this.tEbMphw = j17;
        this.vzUOf = str13;
        this.tsE7SX = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, this.njNibPNp, false);
        AAnYcst.mK94T(parcel, 3, this.vo5p9AUA, false);
        AAnYcst.mK94T(parcel, 4, this.gmzPK, false);
        AAnYcst.mK94T(parcel, 5, this.zYD7SXW6, false);
        AAnYcst.oyaOvpOs(parcel, 6, this.xINpNt2d);
        AAnYcst.oyaOvpOs(parcel, 7, this.fdmP9GD);
        AAnYcst.mK94T(parcel, 8, this.vskcqLTQ, false);
        AAnYcst.eLbhX59K(parcel, 9, this.pz7TsV);
        AAnYcst.eLbhX59K(parcel, 10, this.dNE3s);
        AAnYcst.oyaOvpOs(parcel, 11, this.i2VlO);
        AAnYcst.mK94T(parcel, 12, this.zigsCJW, false);
        AAnYcst.oyaOvpOs(parcel, 13, this.ca3iT);
        AAnYcst.oyaOvpOs(parcel, 14, this.bBHqyf);
        AAnYcst.yxejkub(parcel, 15, this.xnFvJEz);
        AAnYcst.eLbhX59K(parcel, 16, this.cOkM2);
        AAnYcst.eLbhX59K(parcel, 18, this.sRtu3PUY);
        AAnYcst.mK94T(parcel, 19, this.ytgMq, false);
        AAnYcst.zDWsfFRp(parcel, 21, this.lw3QOa, false);
        AAnYcst.oyaOvpOs(parcel, 22, this.qLTwSRg);
        AAnYcst.nyeBEo(parcel, 23, this.kEFka3, false);
        AAnYcst.mK94T(parcel, 24, this.nhkrxQ, false);
        AAnYcst.mK94T(parcel, 25, this.gzG2nSGx, false);
        AAnYcst.mK94T(parcel, 26, this.aunfN, false);
        AAnYcst.mK94T(parcel, 27, this.lxTJQA, false);
        AAnYcst.eLbhX59K(parcel, 28, this.c7YX1WU9);
        AAnYcst.oyaOvpOs(parcel, 29, this.unpHX);
        AAnYcst.yxejkub(parcel, 30, this.jac3rpKK);
        AAnYcst.mK94T(parcel, 31, this.egwiL, false);
        AAnYcst.yxejkub(parcel, 32, this.hPPIn);
        AAnYcst.oyaOvpOs(parcel, 34, this.tEbMphw);
        AAnYcst.mK94T(parcel, 35, this.vzUOf, false);
        AAnYcst.mK94T(parcel, 36, this.tsE7SX, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public zzp(String str, String str2, String str3, String str4, long j10, long j11, String str5, boolean z10, boolean z11, long j12, String str6, long j13, long j14, int i10, boolean z12, boolean z13, String str7, Boolean bool, long j15, List list, String str8, String str9, String str10, String str11, boolean z14, long j16, int i11, String str12, int i12, long j17, String str13, String str14) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
        this.i2VlO = j12;
        this.zYD7SXW6 = str4;
        this.xINpNt2d = j10;
        this.fdmP9GD = j11;
        this.vskcqLTQ = str5;
        this.pz7TsV = z10;
        this.dNE3s = z11;
        this.zigsCJW = str6;
        this.ca3iT = j13;
        this.bBHqyf = j14;
        this.xnFvJEz = i10;
        this.cOkM2 = z12;
        this.sRtu3PUY = z13;
        this.ytgMq = str7;
        this.lw3QOa = bool;
        this.qLTwSRg = j15;
        this.kEFka3 = list;
        this.nhkrxQ = str8;
        this.gzG2nSGx = str9;
        this.aunfN = str10;
        this.lxTJQA = str11;
        this.c7YX1WU9 = z14;
        this.unpHX = j16;
        this.jac3rpKK = i11;
        this.egwiL = str12;
        this.hPPIn = i12;
        this.tEbMphw = j17;
        this.vzUOf = str13;
        this.tsE7SX = str14;
    }
}
