package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import bcbyb2.ZKBAd;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzbh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbh> CREATOR = new ZKBAd();
    public final String gmzPK;
    public final String njNibPNp;
    public final zzbc vo5p9AUA;
    public final long zYD7SXW6;

    public zzbh(zzbh zzbhVar, long j10) {
        VVpVRy.uTIfLNK0(zzbhVar);
        this.njNibPNp = zzbhVar.njNibPNp;
        this.vo5p9AUA = zzbhVar.vo5p9AUA;
        this.gmzPK = zzbhVar.gmzPK;
        this.zYD7SXW6 = j10;
    }

    public final String toString() {
        return "origin=" + this.gmzPK + ",name=" + this.njNibPNp + ",params=" + String.valueOf(this.vo5p9AUA);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, this.njNibPNp, false);
        AAnYcst.c1pvtY(parcel, 3, this.vo5p9AUA, i10, false);
        AAnYcst.mK94T(parcel, 4, this.gmzPK, false);
        AAnYcst.oyaOvpOs(parcel, 5, this.zYD7SXW6);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public zzbh(String str, zzbc zzbcVar, String str2, long j10) {
        this.njNibPNp = str;
        this.vo5p9AUA = zzbcVar;
        this.gmzPK = str2;
        this.zYD7SXW6 = j10;
    }
}
