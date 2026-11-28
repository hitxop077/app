package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new AAnYcst();
    public final FastJsonResponse.Field gmzPK;
    public final int njNibPNp;
    public final String vo5p9AUA;

    public zam(int i10, String str, FastJsonResponse.Field field) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.gmzPK = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, i11);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, this.gmzPK, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public zam(String str, FastJsonResponse.Field field) {
        this.njNibPNp = 1;
        this.vo5p9AUA = str;
        this.gmzPK = field;
    }
}
