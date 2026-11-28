package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import g2e9ul.LksRT6;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzas extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzas> CREATOR = new LksRT6();
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final int zYD7SXW6;

    public zzas(int i10, int i11, int i12, int i13) {
        VVpVRy.jAM6dcNA(i10 >= 0 && i10 <= 23, "Start hour must be in range [0, 23].");
        VVpVRy.jAM6dcNA(i11 >= 0 && i11 <= 59, "Start minute must be in range [0, 59].");
        VVpVRy.jAM6dcNA(i12 >= 0 && i12 <= 23, "End hour must be in range [0, 23].");
        VVpVRy.jAM6dcNA(i13 >= 0 && i13 <= 59, "End minute must be in range [0, 59].");
        VVpVRy.jAM6dcNA(((i10 + i11) + i12) + i13 > 0, "Parameters can't be all 0.");
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzas)) {
            return false;
        }
        zzas zzasVar = (zzas) obj;
        return this.njNibPNp == zzasVar.njNibPNp && this.vo5p9AUA == zzasVar.vo5p9AUA && this.gmzPK == zzasVar.gmzPK && this.zYD7SXW6 == zzasVar.zYD7SXW6;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), Integer.valueOf(this.vo5p9AUA), Integer.valueOf(this.gmzPK), Integer.valueOf(this.zYD7SXW6));
    }

    public final String toString() {
        int i10 = this.njNibPNp;
        int length = String.valueOf(i10).length();
        int i11 = this.vo5p9AUA;
        int length2 = String.valueOf(i11).length();
        int i12 = this.gmzPK;
        int length3 = String.valueOf(i12).length();
        int i13 = this.zYD7SXW6;
        StringBuilder sb2 = new StringBuilder(length + 50 + length2 + 10 + length3 + 12 + String.valueOf(i13).length() + 1);
        sb2.append("UserPreferredSleepWindow [startHour=");
        sb2.append(i10);
        sb2.append(", startMinute=");
        sb2.append(i11);
        sb2.append(", endHour=");
        sb2.append(i12);
        sb2.append(", endMinute=");
        sb2.append(i13);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        VVpVRy.uTIfLNK0(parcel);
        int i11 = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, i11);
        AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        AAnYcst.yxejkub(parcel, 4, this.zYD7SXW6);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
