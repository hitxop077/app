package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import uchv3v.EY5bX;
import uchv3v.O5Z56VT6;
import uchv3v.QChIE25g;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new EY5bX();
    public final int gmzPK;
    public final boolean njNibPNp;
    public final String vo5p9AUA;
    public final long xINpNt2d;
    public final int zYD7SXW6;

    public zzr(boolean z10, String str, int i10, int i11, long j10) {
        this.njNibPNp = z10;
        this.vo5p9AUA = str;
        this.gmzPK = QChIE25g.eszJ2B0a(i10) - 1;
        this.zYD7SXW6 = O5Z56VT6.eszJ2B0a(i11) - 1;
        this.xINpNt2d = j10;
    }

    public final int egsKh() {
        return O5Z56VT6.eszJ2B0a(this.zYD7SXW6);
    }

    public final long q1ORKN() {
        return this.xINpNt2d;
    }

    public final String qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.eLbhX59K(parcel, 1, this.njNibPNp);
        AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        AAnYcst.yxejkub(parcel, 4, this.zYD7SXW6);
        AAnYcst.oyaOvpOs(parcel, 5, this.xINpNt2d);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final int yxejkub() {
        return QChIE25g.eszJ2B0a(this.gmzPK);
    }

    public final boolean zza() {
        return this.njNibPNp;
    }
}
