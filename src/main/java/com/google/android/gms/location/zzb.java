package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import g2e9ul.RkdvoZ;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new RkdvoZ();
    public String dNE3s;
    public final boolean fdmP9GD;
    public final WorkSource gmzPK;
    public final long njNibPNp;
    public final long pz7TsV;
    public final boolean vo5p9AUA;
    public final String vskcqLTQ;
    public final int[] xINpNt2d;
    public final String zYD7SXW6;

    public zzb(long j10, boolean z10, WorkSource workSource, String str, int[] iArr, boolean z11, String str2, long j11, String str3) {
        this.njNibPNp = j10;
        this.vo5p9AUA = z10;
        this.gmzPK = workSource;
        this.zYD7SXW6 = str;
        this.xINpNt2d = iArr;
        this.fdmP9GD = z11;
        this.vskcqLTQ = str2;
        this.pz7TsV = j11;
        this.dNE3s = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        VVpVRy.uTIfLNK0(parcel);
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.oyaOvpOs(parcel, 1, this.njNibPNp);
        AAnYcst.eLbhX59K(parcel, 2, this.vo5p9AUA);
        AAnYcst.c1pvtY(parcel, 3, this.gmzPK, i10, false);
        AAnYcst.mK94T(parcel, 4, this.zYD7SXW6, false);
        AAnYcst.mTWLV(parcel, 5, this.xINpNt2d, false);
        AAnYcst.eLbhX59K(parcel, 6, this.fdmP9GD);
        AAnYcst.mK94T(parcel, 7, this.vskcqLTQ, false);
        AAnYcst.oyaOvpOs(parcel, 8, this.pz7TsV);
        AAnYcst.mK94T(parcel, 9, this.dNE3s, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
