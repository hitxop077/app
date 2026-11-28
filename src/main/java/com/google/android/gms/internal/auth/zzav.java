package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import d17lfwm.RFQ3AA8;
import f5zilcb.VVpVRy;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzav> CREATOR = new RFQ3AA8();
    public final int gmzPK;
    public final int njNibPNp = 1;
    public final String vo5p9AUA;

    public zzav(int i10, String str, int i11) {
        this.vo5p9AUA = (String) VVpVRy.uTIfLNK0(str);
        this.gmzPK = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
