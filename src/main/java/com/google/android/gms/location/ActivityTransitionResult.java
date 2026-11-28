package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import g2e9ul.ZKBAd;
import java.util.Collections;
import java.util.List;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ActivityTransitionResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionResult> CREATOR = new ZKBAd();
    public final List njNibPNp;
    public Bundle vo5p9AUA;

    public ActivityTransitionResult(List list) {
        this.vo5p9AUA = null;
        VVpVRy.uYRSwDm(list, "transitionEvents list can't be null.");
        if (!list.isEmpty()) {
            for (int i10 = 1; i10 < list.size(); i10++) {
                int i11 = i10 - 1;
                VVpVRy.eLbhX59K(((ActivityTransitionEvent) list.get(i10)).q1ORKN() >= ((ActivityTransitionEvent) list.get(i11)).q1ORKN(), "Transition out of order: ts1=%d, ts2=%d", Long.valueOf(((ActivityTransitionEvent) list.get(i10)).q1ORKN()), Long.valueOf(((ActivityTransitionEvent) list.get(i11)).q1ORKN()));
            }
        }
        this.njNibPNp = Collections.unmodifiableList(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.njNibPNp.equals(((ActivityTransitionResult) obj).njNibPNp);
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    public List qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        VVpVRy.uTIfLNK0(parcel);
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.jdF33N(parcel, 1, qLLw0g(), false);
        AAnYcst.ivfTYNl(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public ActivityTransitionResult(List list, Bundle bundle) {
        this(list);
        this.vo5p9AUA = bundle;
    }
}
