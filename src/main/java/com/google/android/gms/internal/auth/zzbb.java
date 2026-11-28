package com.google.android.gms.internal.auth;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import d17lfwm.XbU7b;
import f5zilcb.VVpVRy;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzbb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbb> CREATOR = new XbU7b();
    public final PendingIntent gmzPK;
    public final int njNibPNp = 1;
    public final String vo5p9AUA;

    public zzbb(int i10, String str, PendingIntent pendingIntent) {
        this.vo5p9AUA = (String) VVpVRy.uTIfLNK0(str);
        this.gmzPK = (PendingIntent) VVpVRy.uTIfLNK0(pendingIntent);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.c1pvtY(parcel, 3, this.gmzPK, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
