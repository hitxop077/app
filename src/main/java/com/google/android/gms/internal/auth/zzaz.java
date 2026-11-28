package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import d17lfwm.N1vNRFSd;
import f5zilcb.VVpVRy;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzaz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaz> CREATOR = new N1vNRFSd();
    public final byte[] gmzPK;
    public final int njNibPNp = 1;
    public final String vo5p9AUA;

    public zzaz(int i10, String str, byte[] bArr) {
        this.vo5p9AUA = (String) VVpVRy.uTIfLNK0(str);
        this.gmzPK = (byte[]) VVpVRy.uTIfLNK0(bArr);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.dUI84(parcel, 3, this.gmzPK, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
