package com.google.android.gms.auth.api.proxy;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import m75fde.RFQ3AA8;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ProxyResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ProxyResponse> CREATOR = new RFQ3AA8();
    public final Bundle fdmP9GD;
    public final int gmzPK;
    public final int njNibPNp;
    public final PendingIntent vo5p9AUA;
    public final int xINpNt2d;
    public final byte[] zYD7SXW6;

    public ProxyResponse(int i10, int i11, PendingIntent pendingIntent, int i12, Bundle bundle, byte[] bArr) {
        this.xINpNt2d = i10;
        this.njNibPNp = i11;
        this.gmzPK = i12;
        this.fdmP9GD = bundle;
        this.zYD7SXW6 = bArr;
        this.vo5p9AUA = pendingIntent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        AAnYcst.ivfTYNl(parcel, 4, this.fdmP9GD, false);
        AAnYcst.dUI84(parcel, 5, this.zYD7SXW6, false);
        AAnYcst.yxejkub(parcel, 1000, this.xINpNt2d);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
