package com.google.android.gms.auth.api.proxy;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import m75fde.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ProxyRequest extends AbstractSafeParcelable {
    public Bundle fdmP9GD;
    public final long gmzPK;
    public final String njNibPNp;
    public final int vo5p9AUA;
    public final int xINpNt2d;
    public final byte[] zYD7SXW6;
    public static final Parcelable.Creator<ProxyRequest> CREATOR = new AAnYcst();
    public static final int vskcqLTQ = 0;
    public static final int pz7TsV = 1;
    public static final int dNE3s = 2;
    public static final int i2VlO = 3;
    public static final int zigsCJW = 4;
    public static final int ca3iT = 5;
    public static final int bBHqyf = 6;
    public static final int xnFvJEz = 7;
    public static final int cOkM2 = 7;

    public ProxyRequest(int i10, String str, int i11, long j10, byte[] bArr, Bundle bundle) {
        this.xINpNt2d = i10;
        this.njNibPNp = str;
        this.vo5p9AUA = i11;
        this.gmzPK = j10;
        this.zYD7SXW6 = bArr;
        this.fdmP9GD = bundle;
    }

    public String toString() {
        return "ProxyRequest[ url: " + this.njNibPNp + ", method: " + this.vo5p9AUA + " ]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, this.njNibPNp, false);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.dUI84(parcel, 4, this.zYD7SXW6, false);
        yp21t1.AAnYcst.ivfTYNl(parcel, 5, this.fdmP9GD, false);
        yp21t1.AAnYcst.yxejkub(parcel, 1000, this.xINpNt2d);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
