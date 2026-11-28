package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import g2e9ul.O5Z56VT6;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class zzal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzal> CREATOR = new O5Z56VT6();
    public final long gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final long zYD7SXW6;

    public zzal(int i10, int i11, long j10, long j11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = j10;
        this.zYD7SXW6 = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzal) {
            zzal zzalVar = (zzal) obj;
            if (this.njNibPNp == zzalVar.njNibPNp && this.vo5p9AUA == zzalVar.vo5p9AUA && this.gmzPK == zzalVar.gmzPK && this.zYD7SXW6 == zzalVar.zYD7SXW6) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.vo5p9AUA), Integer.valueOf(this.njNibPNp), Long.valueOf(this.zYD7SXW6), Long.valueOf(this.gmzPK));
    }

    public final String toString() {
        int i10 = this.njNibPNp;
        int length = String.valueOf(i10).length();
        int i11 = this.vo5p9AUA;
        int length2 = String.valueOf(i11).length();
        long j10 = this.zYD7SXW6;
        int length3 = String.valueOf(j10).length();
        long j11 = this.gmzPK;
        StringBuilder sb2 = new StringBuilder(length + 50 + length2 + 18 + length3 + 17 + String.valueOf(j11).length());
        sb2.append("NetworkLocationStatus: Wifi status: ");
        sb2.append(i10);
        sb2.append(" Cell status: ");
        sb2.append(i11);
        sb2.append(" elapsed time NS: ");
        sb2.append(j10);
        sb2.append(" system time ms: ");
        sb2.append(j11);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, i11);
        AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        AAnYcst.oyaOvpOs(parcel, 3, this.gmzPK);
        AAnYcst.oyaOvpOs(parcel, 4, this.zYD7SXW6);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
