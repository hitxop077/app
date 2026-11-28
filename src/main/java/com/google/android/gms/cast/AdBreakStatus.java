package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import mo6arccs.AAnYcst;
import mo6arccs.MY3jR;
import pdtz1zs.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AdBreakStatus extends AbstractSafeParcelable {
    public final String gmzPK;
    public final long njNibPNp;
    public final long vo5p9AUA;
    public final long xINpNt2d;
    public final String zYD7SXW6;
    public static final AAnYcst fdmP9GD = new AAnYcst("AdBreakStatus");
    public static final Parcelable.Creator<AdBreakStatus> CREATOR = new PGzD6265();

    public AdBreakStatus(long j10, long j11, String str, String str2, long j12) {
        this.njNibPNp = j10;
        this.vo5p9AUA = j11;
        this.gmzPK = str;
        this.zYD7SXW6 = str2;
        this.xINpNt2d = j12;
    }

    public long egsKh() {
        return this.njNibPNp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdBreakStatus)) {
            return false;
        }
        AdBreakStatus adBreakStatus = (AdBreakStatus) obj;
        return this.njNibPNp == adBreakStatus.njNibPNp && this.vo5p9AUA == adBreakStatus.vo5p9AUA && MY3jR.osx7Pl0E(this.gmzPK, adBreakStatus.gmzPK) && MY3jR.osx7Pl0E(this.zYD7SXW6, adBreakStatus.zYD7SXW6) && this.xINpNt2d == adBreakStatus.xINpNt2d;
    }

    public long fIz14cTt() {
        return this.xINpNt2d;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Long.valueOf(this.njNibPNp), Long.valueOf(this.vo5p9AUA), this.gmzPK, this.zYD7SXW6, Long.valueOf(this.xINpNt2d));
    }

    public String q1ORKN() {
        return this.gmzPK;
    }

    public String qLLw0g() {
        return this.zYD7SXW6;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 2, egsKh());
        yp21t1.AAnYcst.oyaOvpOs(parcel, 3, yxejkub());
        yp21t1.AAnYcst.mK94T(parcel, 4, q1ORKN(), false);
        yp21t1.AAnYcst.mK94T(parcel, 5, qLLw0g(), false);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 6, fIz14cTt());
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public long yxejkub() {
        return this.vo5p9AUA;
    }
}
