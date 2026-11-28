package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import g2e9ul.IMpOqqn;
import java.lang.reflect.Array;
import java.util.List;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ActivityRecognitionResult extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<ActivityRecognitionResult> CREATOR = new IMpOqqn();
    public long gmzPK;
    public List njNibPNp;
    public long vo5p9AUA;
    public Bundle xINpNt2d;
    public int zYD7SXW6;

    public ActivityRecognitionResult(List list, long j10, long j11, int i10, Bundle bundle) {
        VVpVRy.aXYSYCVY((list == null || list.isEmpty()) ? false : true, "Must have at least 1 detected activity");
        VVpVRy.aXYSYCVY(j10 > 0 && j11 > 0, "Must set times");
        this.njNibPNp = list;
        this.vo5p9AUA = j10;
        this.gmzPK = j11;
        this.zYD7SXW6 = i10;
        this.xINpNt2d = bundle;
    }

    private static boolean qLLw0g(Bundle bundle, Bundle bundle2) {
        int length;
        if (bundle == null) {
            return bundle2 == null;
        }
        if (bundle2 == null || bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (obj instanceof Bundle) {
                if (!qLLw0g(bundle.getBundle(str), bundle2.getBundle(str))) {
                    return false;
                }
            } else {
                if (obj.getClass().isArray()) {
                    if (obj2 != null && obj2.getClass().isArray() && (length = Array.getLength(obj)) == Array.getLength(obj2)) {
                        for (int i10 = 0; i10 < length; i10++) {
                            if (Lx1jI.eszJ2B0a(Array.get(obj, i10), Array.get(obj2, i10))) {
                            }
                        }
                    }
                    return false;
                }
                if (!obj.equals(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityRecognitionResult activityRecognitionResult = (ActivityRecognitionResult) obj;
            if (this.vo5p9AUA == activityRecognitionResult.vo5p9AUA && this.gmzPK == activityRecognitionResult.gmzPK && this.zYD7SXW6 == activityRecognitionResult.zYD7SXW6 && Lx1jI.eszJ2B0a(this.njNibPNp, activityRecognitionResult.njNibPNp) && qLLw0g(this.xINpNt2d, activityRecognitionResult.xINpNt2d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(Long.valueOf(this.vo5p9AUA), Long.valueOf(this.gmzPK), Integer.valueOf(this.zYD7SXW6), this.njNibPNp, this.xINpNt2d);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.njNibPNp);
        long j10 = this.vo5p9AUA;
        long j11 = this.gmzPK;
        int length = strValueOf.length();
        StringBuilder sb2 = new StringBuilder(length + 59 + String.valueOf(j10).length() + 24 + String.valueOf(j11).length() + 1);
        sb2.append("ActivityRecognitionResult [probableActivities=");
        sb2.append(strValueOf);
        sb2.append(", timeMillis=");
        sb2.append(j10);
        sb2.append(", elapsedRealtimeMillis=");
        sb2.append(j11);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.jdF33N(parcel, 1, this.njNibPNp, false);
        AAnYcst.oyaOvpOs(parcel, 2, this.vo5p9AUA);
        AAnYcst.oyaOvpOs(parcel, 3, this.gmzPK);
        AAnYcst.yxejkub(parcel, 4, this.zYD7SXW6);
        AAnYcst.ivfTYNl(parcel, 5, this.xINpNt2d, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
