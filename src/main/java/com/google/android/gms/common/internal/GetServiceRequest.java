package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.D4KLUvX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new D4KLUvX();
    public static final Scope[] cOkM2 = new Scope[0];
    public static final Feature[] sRtu3PUY = new Feature[0];
    public boolean bBHqyf;
    public final int ca3iT;
    public Feature[] dNE3s;
    public Scope[] fdmP9GD;
    public final int gmzPK;
    public Feature[] i2VlO;
    public final int njNibPNp;
    public Account pz7TsV;
    public final int vo5p9AUA;
    public Bundle vskcqLTQ;
    public IBinder xINpNt2d;
    public final String xnFvJEz;
    public String zYD7SXW6;
    public final boolean zigsCJW;

    public GetServiceRequest(int i10, int i11, int i12, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, Feature[] featureArr, Feature[] featureArr2, boolean z10, int i13, boolean z11, String str2) {
        scopeArr = scopeArr == null ? cOkM2 : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        featureArr = featureArr == null ? sRtu3PUY : featureArr;
        featureArr2 = featureArr2 == null ? sRtu3PUY : featureArr2;
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        if ("com.google.android.gms".equals(str)) {
            this.zYD7SXW6 = "com.google.android.gms";
        } else {
            this.zYD7SXW6 = str;
        }
        if (i10 < 2) {
            this.pz7TsV = iBinder != null ? MY3jR.jcL6PiUV(AAnYcst.MY3jR.ouycaSm(iBinder)) : null;
        } else {
            this.xINpNt2d = iBinder;
            this.pz7TsV = account;
        }
        this.fdmP9GD = scopeArr;
        this.vskcqLTQ = bundle;
        this.dNE3s = featureArr;
        this.i2VlO = featureArr2;
        this.zigsCJW = z10;
        this.ca3iT = i13;
        this.bBHqyf = z11;
        this.xnFvJEz = str2;
    }

    public String qLLw0g() {
        return this.xnFvJEz;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        D4KLUvX.eszJ2B0a(this, parcel, i10);
    }
}
