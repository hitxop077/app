package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import g2e9ul.AliKj1I;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ActivityTransitionEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionEvent> CREATOR = new AliKj1I();
    public final long gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;

    public ActivityTransitionEvent(int i10, int i11, long j10) {
        ActivityTransition.yxejkub(i11);
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = j10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransitionEvent)) {
            return false;
        }
        ActivityTransitionEvent activityTransitionEvent = (ActivityTransitionEvent) obj;
        return this.njNibPNp == activityTransitionEvent.njNibPNp && this.vo5p9AUA == activityTransitionEvent.vo5p9AUA && this.gmzPK == activityTransitionEvent.gmzPK;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), Integer.valueOf(this.vo5p9AUA), Long.valueOf(this.gmzPK));
    }

    public long q1ORKN() {
        return this.gmzPK;
    }

    public int qLLw0g() {
        return this.njNibPNp;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.njNibPNp;
        StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length() + 13);
        sb3.append("ActivityType ");
        sb3.append(i10);
        sb2.append(sb3.toString());
        sb2.append(" ");
        int i11 = this.vo5p9AUA;
        StringBuilder sb4 = new StringBuilder(String.valueOf(i11).length() + 15);
        sb4.append("TransitionType ");
        sb4.append(i11);
        sb2.append(sb4.toString());
        sb2.append(" ");
        long j10 = this.gmzPK;
        StringBuilder sb5 = new StringBuilder(String.valueOf(j10).length() + 21);
        sb5.append("ElapsedRealTimeNanos ");
        sb5.append(j10);
        sb2.append(sb5.toString());
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        VVpVRy.uTIfLNK0(parcel);
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, qLLw0g());
        AAnYcst.yxejkub(parcel, 2, yxejkub());
        AAnYcst.oyaOvpOs(parcel, 3, q1ORKN());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.vo5p9AUA;
    }
}
