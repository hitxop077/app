package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import g2e9ul.JmXmcSi;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SleepClassifyEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SleepClassifyEvent> CREATOR = new JmXmcSi();
    public final int dNE3s;
    public final int fdmP9GD;
    public final int gmzPK;
    public final int njNibPNp;
    public final boolean pz7TsV;
    public final int vo5p9AUA;
    public final int vskcqLTQ;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    public SleepClassifyEvent(int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10, int i17) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = i13;
        this.xINpNt2d = i14;
        this.fdmP9GD = i15;
        this.vskcqLTQ = i16;
        this.pz7TsV = z10;
        this.dNE3s = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SleepClassifyEvent)) {
            return false;
        }
        SleepClassifyEvent sleepClassifyEvent = (SleepClassifyEvent) obj;
        return this.njNibPNp == sleepClassifyEvent.njNibPNp && this.vo5p9AUA == sleepClassifyEvent.vo5p9AUA;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), Integer.valueOf(this.vo5p9AUA));
    }

    public int q1ORKN() {
        return this.zYD7SXW6;
    }

    public int qLLw0g() {
        return this.vo5p9AUA;
    }

    public String toString() {
        int i10 = this.njNibPNp;
        int length = String.valueOf(i10).length();
        int i11 = this.vo5p9AUA;
        int length2 = String.valueOf(i11).length();
        int i12 = this.gmzPK;
        int length3 = String.valueOf(i12).length();
        int i13 = this.zYD7SXW6;
        StringBuilder sb2 = new StringBuilder(length + 6 + length2 + 8 + length3 + 7 + String.valueOf(i13).length());
        sb2.append(i10);
        sb2.append(" Conf:");
        sb2.append(i11);
        sb2.append(" Motion:");
        sb2.append(i12);
        sb2.append(" Light:");
        sb2.append(i13);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        VVpVRy.uTIfLNK0(parcel);
        int i11 = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, i11);
        AAnYcst.yxejkub(parcel, 2, qLLw0g());
        AAnYcst.yxejkub(parcel, 3, yxejkub());
        AAnYcst.yxejkub(parcel, 4, q1ORKN());
        AAnYcst.yxejkub(parcel, 5, this.xINpNt2d);
        AAnYcst.yxejkub(parcel, 6, this.fdmP9GD);
        AAnYcst.yxejkub(parcel, 7, this.vskcqLTQ);
        AAnYcst.eLbhX59K(parcel, 8, this.pz7TsV);
        AAnYcst.yxejkub(parcel, 9, this.dNE3s);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.gmzPK;
    }
}
