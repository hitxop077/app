package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import d17lfwm.JQAVH;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzbw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbw> CREATOR = new JQAVH();
    public final int njNibPNp;
    public String vo5p9AUA;

    public zzbw(int i10, String str) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
