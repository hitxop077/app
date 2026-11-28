package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import g2e9ul.GMtmhHQ;
import g2e9ul.ItX6BnZf;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ActivityTransitionRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionRequest> CREATOR = new GMtmhHQ();
    public static final Comparator xINpNt2d = new ItX6BnZf();
    public final List gmzPK;
    public final List njNibPNp;
    public final String vo5p9AUA;
    public String zYD7SXW6;

    public ActivityTransitionRequest(List list, String str, List list2, String str2) {
        VVpVRy.uYRSwDm(list, "transitions can't be null");
        VVpVRy.aXYSYCVY(!list.isEmpty(), "transitions can't be empty.");
        VVpVRy.uTIfLNK0(list);
        TreeSet treeSet = new TreeSet(xINpNt2d);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ActivityTransition activityTransition = (ActivityTransition) it2.next();
            VVpVRy.aXYSYCVY(treeSet.add(activityTransition), String.format("Found duplicated transition: %s.", activityTransition));
        }
        this.njNibPNp = Collections.unmodifiableList(list);
        this.vo5p9AUA = str;
        this.gmzPK = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
        this.zYD7SXW6 = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityTransitionRequest activityTransitionRequest = (ActivityTransitionRequest) obj;
            if (Lx1jI.eszJ2B0a(this.njNibPNp, activityTransitionRequest.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, activityTransitionRequest.vo5p9AUA) && Lx1jI.eszJ2B0a(this.zYD7SXW6, activityTransitionRequest.zYD7SXW6) && Lx1jI.eszJ2B0a(this.gmzPK, activityTransitionRequest.gmzPK)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.njNibPNp.hashCode() * 31;
        String str = this.vo5p9AUA;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        List list = this.gmzPK;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.zYD7SXW6;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        List list = this.gmzPK;
        String strValueOf = String.valueOf(this.njNibPNp);
        String strValueOf2 = String.valueOf(list);
        String str = this.zYD7SXW6;
        int length = strValueOf.length();
        String str2 = this.vo5p9AUA;
        int length2 = String.valueOf(str2).length();
        StringBuilder sb2 = new StringBuilder(length + 48 + length2 + 12 + strValueOf2.length() + 18 + String.valueOf(str).length() + 1);
        sb2.append("ActivityTransitionRequest [mTransitions=");
        sb2.append(strValueOf);
        sb2.append(", mTag='");
        sb2.append(str2);
        sb2.append("', mClients=");
        sb2.append(strValueOf2);
        sb2.append(", mAttributionTag=");
        sb2.append(str);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        VVpVRy.uTIfLNK0(parcel);
        List list = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.jdF33N(parcel, 1, list, false);
        AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.jdF33N(parcel, 3, this.gmzPK, false);
        AAnYcst.mK94T(parcel, 4, this.zYD7SXW6, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
