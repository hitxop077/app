package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class zzdt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdt> CREATOR = new MHwrO();
    public final String fdmP9GD;
    public final boolean gmzPK;
    public final long njNibPNp;
    public final String pz7TsV;
    public final long vo5p9AUA;
    public final Bundle vskcqLTQ;
    public final String xINpNt2d;
    public final String zYD7SXW6;

    public zzdt(long j10, long j11, boolean z10, String str, String str2, String str3, Bundle bundle, String str4) {
        this.njNibPNp = j10;
        this.vo5p9AUA = j11;
        this.gmzPK = z10;
        this.zYD7SXW6 = str;
        this.xINpNt2d = str2;
        this.fdmP9GD = str3;
        this.vskcqLTQ = bundle;
        this.pz7TsV = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.eLbhX59K(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.mK94T(parcel, 4, this.zYD7SXW6, false);
        yp21t1.AAnYcst.mK94T(parcel, 5, this.xINpNt2d, false);
        yp21t1.AAnYcst.mK94T(parcel, 6, this.fdmP9GD, false);
        yp21t1.AAnYcst.ivfTYNl(parcel, 7, this.vskcqLTQ, false);
        yp21t1.AAnYcst.mK94T(parcel, 8, this.pz7TsV, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
