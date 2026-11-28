package com.google.firebase.appindexing.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p459p.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzz> CREATOR = new AAnYcst();
    public final String fdmP9GD;
    public final String[] gmzPK;
    public final int njNibPNp;
    public final Thing[] vo5p9AUA;
    public final String vskcqLTQ;
    public final zzc xINpNt2d;
    public final String[] zYD7SXW6;

    public zzz(int i10, Thing[] thingArr, String[] strArr, String[] strArr2, zzc zzcVar, String str, String str2) {
        if (i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 6 && i10 != 7) {
            i10 = 0;
        }
        this.njNibPNp = i10;
        this.vo5p9AUA = thingArr;
        this.gmzPK = strArr;
        this.zYD7SXW6 = strArr2;
        this.xINpNt2d = zzcVar;
        this.fdmP9GD = str;
        this.vskcqLTQ = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.wtGiK9b(parcel, 2, this.vo5p9AUA, i10, false);
        yp21t1.AAnYcst.eTQUrp(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.eTQUrp(parcel, 5, this.zYD7SXW6, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 6, this.xINpNt2d, i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 7, this.fdmP9GD, false);
        yp21t1.AAnYcst.mK94T(parcel, 8, this.vskcqLTQ, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
