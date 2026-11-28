package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zav;
import qkwfhx.HicDZW;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new HicDZW();
    public final zav gmzPK;
    public final int njNibPNp;
    public final ConnectionResult vo5p9AUA;

    public zak(int i10, ConnectionResult connectionResult, zav zavVar) {
        this.njNibPNp = i10;
        this.vo5p9AUA = connectionResult;
        this.gmzPK = zavVar;
    }

    public final zav q1ORKN() {
        return this.gmzPK;
    }

    public final ConnectionResult qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        AAnYcst.c1pvtY(parcel, 3, this.gmzPK, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
