package com.google.android.gms.internal.icing;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzx extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzx> CREATOR = new O4Wup9pT();
    public final String dNE3s;
    public final boolean fdmP9GD;
    public int gmzPK;
    public final zzi njNibPNp;
    public int pz7TsV;
    public final long vo5p9AUA;
    public int vskcqLTQ;
    public final zzg xINpNt2d;
    public final String zYD7SXW6;

    public zzx(zzi zziVar, long j10, int i10, String str, zzg zzgVar, boolean z10, int i11, int i12, String str2) {
        this.njNibPNp = zziVar;
        this.vo5p9AUA = j10;
        this.gmzPK = i10;
        this.zYD7SXW6 = str;
        this.xINpNt2d = zzgVar;
        this.fdmP9GD = z10;
        this.vskcqLTQ = i11;
        this.pz7TsV = i12;
        this.dNE3s = str2;
    }

    public final String toString() {
        return String.format(Locale.US, "UsageInfo[documentId=%s, timestamp=%d, usageType=%d, status=%d]", this.njNibPNp, Long.valueOf(this.vo5p9AUA), Integer.valueOf(this.gmzPK), Integer.valueOf(this.pz7TsV));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, this.njNibPNp, i10, false);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.mK94T(parcel, 4, this.zYD7SXW6, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 5, this.xINpNt2d, i10, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 6, this.fdmP9GD);
        yp21t1.AAnYcst.yxejkub(parcel, 7, this.vskcqLTQ);
        yp21t1.AAnYcst.yxejkub(parcel, 8, this.pz7TsV);
        yp21t1.AAnYcst.mK94T(parcel, 9, this.dNE3s, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
