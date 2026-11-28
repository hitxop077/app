package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import bcbyb2.ZEKVV;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zznk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zznk> CREATOR = new ZEKVV();
    public final int gmzPK;
    public final String njNibPNp;
    public final long vo5p9AUA;

    public zznk(String str, long j10, int i10) {
        this.njNibPNp = str;
        this.vo5p9AUA = j10;
        this.gmzPK = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, this.njNibPNp, false);
        AAnYcst.oyaOvpOs(parcel, 2, this.vo5p9AUA);
        AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
