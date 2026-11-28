package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import bchhm.RFQ3AA8;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zac> CREATOR = new RFQ3AA8();
    public final int gmzPK;
    public final int njNibPNp;
    public final String vo5p9AUA;

    public zac(int i10, String str, int i11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.gmzPK = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, i11);
        AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public zac(String str, int i10) {
        this.njNibPNp = 1;
        this.vo5p9AUA = str;
        this.gmzPK = i10;
    }
}
