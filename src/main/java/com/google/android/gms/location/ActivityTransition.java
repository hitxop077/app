package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import g2e9ul.PGzD6265;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ActivityTransition extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransition> CREATOR = new PGzD6265();
    public final int njNibPNp;
    public final int vo5p9AUA;

    public ActivityTransition(int i10, int i11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
    }

    public static void yxejkub(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= 1) {
            z10 = true;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 30);
        sb2.append("Transition type ");
        sb2.append(i10);
        sb2.append(" is not valid.");
        VVpVRy.aXYSYCVY(z10, sb2.toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransition)) {
            return false;
        }
        ActivityTransition activityTransition = (ActivityTransition) obj;
        return this.njNibPNp == activityTransition.njNibPNp && this.vo5p9AUA == activityTransition.vo5p9AUA;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), Integer.valueOf(this.vo5p9AUA));
    }

    public int q1ORKN() {
        return this.vo5p9AUA;
    }

    public int qLLw0g() {
        return this.njNibPNp;
    }

    public String toString() {
        int i10 = this.njNibPNp;
        int length = String.valueOf(i10).length();
        int i11 = this.vo5p9AUA;
        StringBuilder sb2 = new StringBuilder(length + 52 + String.valueOf(i11).length() + 1);
        sb2.append("ActivityTransition [mActivityType=");
        sb2.append(i10);
        sb2.append(", mTransitionType=");
        sb2.append(i11);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        VVpVRy.uTIfLNK0(parcel);
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, qLLw0g());
        AAnYcst.yxejkub(parcel, 2, q1ORKN());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
