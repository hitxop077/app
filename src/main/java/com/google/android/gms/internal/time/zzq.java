package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new DbVfpSJ();
    public final zzo gmzPK;
    public final zzg njNibPNp;
    public final zzi vo5p9AUA;
    public final List xINpNt2d;
    public final List zYD7SXW6;

    public zzq(zzg zzgVar, zzi zziVar, zzo zzoVar, List list, List list2) {
        Objects.requireNonNull(zzgVar);
        this.njNibPNp = zzgVar;
        Objects.requireNonNull(zziVar);
        this.vo5p9AUA = zziVar;
        Objects.requireNonNull(zzoVar);
        this.gmzPK = zzoVar;
        Objects.requireNonNull(list);
        this.zYD7SXW6 = list;
        Objects.requireNonNull(list2);
        this.xINpNt2d = list2;
    }

    public final List egsKh() {
        return this.xINpNt2d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        return this.njNibPNp.equals(zzqVar.njNibPNp) && this.vo5p9AUA.equals(zzqVar.vo5p9AUA) && this.gmzPK.equals(zzqVar.gmzPK) && this.zYD7SXW6.equals(zzqVar.zYD7SXW6) && this.xINpNt2d.equals(zzqVar.xINpNt2d);
    }

    public final List fIz14cTt() {
        return this.zYD7SXW6;
    }

    public final int hashCode() {
        return Objects.hash(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d);
    }

    public final zzi q1ORKN() {
        return this.vo5p9AUA;
    }

    public final zzg qLLw0g() {
        return this.njNibPNp;
    }

    public final String toString() {
        List list = this.xINpNt2d;
        List list2 = this.zYD7SXW6;
        zzo zzoVar = this.gmzPK;
        zzi zziVar = this.vo5p9AUA;
        return "TimeSignalResult{estimatedError=" + String.valueOf(this.njNibPNp) + ", currentTime=" + String.valueOf(zziVar) + ", acquisitionTicks=" + String.valueOf(zzoVar) + ", pastUnixEpochClockAdjustments=" + String.valueOf(list2) + ", futureUnixEpochClockAdjustments=" + String.valueOf(list) + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, this.njNibPNp, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, this.gmzPK, i10, false);
        yp21t1.AAnYcst.jdF33N(parcel, 4, this.zYD7SXW6, false);
        yp21t1.AAnYcst.jdF33N(parcel, 5, this.xINpNt2d, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final zzo yxejkub() {
        return this.gmzPK;
    }
}
