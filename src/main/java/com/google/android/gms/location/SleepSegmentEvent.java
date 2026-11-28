package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import g2e9ul.Jg4Z0Io9;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SleepSegmentEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SleepSegmentEvent> CREATOR = new Jg4Z0Io9();
    public final int gmzPK;
    public final long njNibPNp;
    public final long vo5p9AUA;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    public SleepSegmentEvent(long j10, long j11, int i10, int i11, int i12) {
        VVpVRy.aXYSYCVY(j10 <= j11, "endTimeMillis must be greater than or equal to startTimeMillis");
        this.njNibPNp = j10;
        this.vo5p9AUA = j11;
        this.gmzPK = i10;
        this.zYD7SXW6 = i11;
        this.xINpNt2d = i12;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SleepSegmentEvent) {
            SleepSegmentEvent sleepSegmentEvent = (SleepSegmentEvent) obj;
            if (this.njNibPNp == sleepSegmentEvent.q1ORKN() && this.vo5p9AUA == sleepSegmentEvent.qLLw0g() && this.gmzPK == sleepSegmentEvent.yxejkub() && this.zYD7SXW6 == sleepSegmentEvent.zYD7SXW6 && this.xINpNt2d == sleepSegmentEvent.xINpNt2d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Long.valueOf(this.njNibPNp), Long.valueOf(this.vo5p9AUA), Integer.valueOf(this.gmzPK));
    }

    public long q1ORKN() {
        return this.njNibPNp;
    }

    public long qLLw0g() {
        return this.vo5p9AUA;
    }

    public String toString() {
        long j10 = this.njNibPNp;
        int length = String.valueOf(j10).length();
        long j11 = this.vo5p9AUA;
        int length2 = String.valueOf(j11).length();
        int i10 = this.gmzPK;
        StringBuilder sb2 = new StringBuilder(length + 24 + length2 + 9 + String.valueOf(i10).length());
        sb2.append("startMillis=");
        sb2.append(j10);
        sb2.append(", endMillis=");
        sb2.append(j11);
        sb2.append(", status=");
        sb2.append(i10);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        VVpVRy.uTIfLNK0(parcel);
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.oyaOvpOs(parcel, 1, q1ORKN());
        AAnYcst.oyaOvpOs(parcel, 2, qLLw0g());
        AAnYcst.yxejkub(parcel, 3, yxejkub());
        AAnYcst.yxejkub(parcel, 4, this.zYD7SXW6);
        AAnYcst.yxejkub(parcel, 5, this.xINpNt2d);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.gmzPK;
    }
}
