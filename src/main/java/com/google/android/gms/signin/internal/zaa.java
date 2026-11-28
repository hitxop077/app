package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Bv3FS;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import qkwfhx.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zaa extends AbstractSafeParcelable implements Bv3FS {
    public static final Parcelable.Creator<zaa> CREATOR = new AAnYcst();
    public Intent gmzPK;
    public final int njNibPNp;
    public int vo5p9AUA;

    public zaa(int i10, int i11, Intent intent) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = intent;
    }

    @Override // com.google.android.gms.common.api.Bv3FS
    public final Status ivfTYNl() {
        return this.vo5p9AUA == 0 ? Status.fdmP9GD : Status.i2VlO;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, i11);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, this.gmzPK, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
