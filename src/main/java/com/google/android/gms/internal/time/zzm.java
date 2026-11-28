package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new MwFCYRl();
    public final zzg gmzPK;
    public final zzg njNibPNp;
    public final zzg vo5p9AUA;
    public final zzg zYD7SXW6;

    public zzm(zzg zzgVar, zzg zzgVar2, zzg zzgVar3, zzg zzgVar4) {
        if (zzgVar3.yxejkub()) {
            throw new IllegalArgumentException("deltaClock == 0");
        }
        if (zzgVar4.q1ORKN()) {
            throw new IllegalArgumentException("deltaClockError must not be negative");
        }
        Objects.requireNonNull(zzgVar);
        this.njNibPNp = zzgVar;
        Objects.requireNonNull(zzgVar2);
        this.vo5p9AUA = zzgVar2;
        this.gmzPK = zzgVar3;
        this.zYD7SXW6 = zzgVar4;
    }

    public final zzg egsKh() {
        return this.vo5p9AUA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzm.class == obj.getClass()) {
            zzm zzmVar = (zzm) obj;
            if (this.njNibPNp.equals(zzmVar.njNibPNp) && this.vo5p9AUA.equals(zzmVar.vo5p9AUA) && this.gmzPK.equals(zzmVar.gmzPK) && this.zYD7SXW6.equals(zzmVar.zYD7SXW6)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
    }

    public final zzg q1ORKN() {
        return this.gmzPK;
    }

    public final zzg qLLw0g() {
        return this.njNibPNp;
    }

    public final String toString() {
        zzg zzgVar = this.zYD7SXW6;
        zzg zzgVar2 = this.gmzPK;
        zzg zzgVar3 = this.vo5p9AUA;
        return "ParcelableClockAdjustmentPeriod{beginRelativePhysical=" + String.valueOf(this.njNibPNp) + ", durationPhysical=" + String.valueOf(zzgVar3) + ", deltaClock=" + String.valueOf(zzgVar2) + ", deltaClockError=" + String.valueOf(zzgVar) + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, this.njNibPNp, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, this.gmzPK, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 4, this.zYD7SXW6, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final zzg yxejkub() {
        return this.zYD7SXW6;
    }
}
