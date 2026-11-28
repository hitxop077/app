package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import g2e9ul.AfGFIA;
import g2e9ul.Qq2TyU2J;
import java.util.Comparator;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class DetectedActivity extends AbstractSafeParcelable {
    public final int njNibPNp;
    public final int vo5p9AUA;
    public static final Comparator gmzPK = new Qq2TyU2J();
    public static final Parcelable.Creator<DetectedActivity> CREATOR = new AfGFIA();

    public DetectedActivity(int i10, int i11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DetectedActivity) {
            DetectedActivity detectedActivity = (DetectedActivity) obj;
            if (this.njNibPNp == detectedActivity.njNibPNp && this.vo5p9AUA == detectedActivity.vo5p9AUA) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), Integer.valueOf(this.vo5p9AUA));
    }

    public int q1ORKN() {
        int i10 = this.njNibPNp;
        if (i10 > 22 || i10 < 0) {
            return 4;
        }
        return i10;
    }

    public int qLLw0g() {
        return this.vo5p9AUA;
    }

    public String toString() {
        String string;
        int iQ1ORKN = q1ORKN();
        if (iQ1ORKN == 0) {
            string = "IN_VEHICLE";
        } else if (iQ1ORKN == 1) {
            string = "ON_BICYCLE";
        } else if (iQ1ORKN == 2) {
            string = "ON_FOOT";
        } else if (iQ1ORKN == 3) {
            string = "STILL";
        } else if (iQ1ORKN == 4) {
            string = "UNKNOWN";
        } else if (iQ1ORKN == 5) {
            string = "TILTING";
        } else if (iQ1ORKN == 7) {
            string = "WALKING";
        } else if (iQ1ORKN == 8) {
            string = "RUNNING";
        } else if (iQ1ORKN != 16) {
            string = iQ1ORKN != 17 ? Integer.toString(iQ1ORKN) : "IN_RAIL_VEHICLE";
        } else {
            string = "IN_ROAD_VEHICLE";
        }
        int i10 = this.vo5p9AUA;
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 36 + String.valueOf(i10).length() + 1);
        sb2.append("DetectedActivity [type=");
        sb2.append(string);
        sb2.append(", confidence=");
        sb2.append(i10);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        VVpVRy.uTIfLNK0(parcel);
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
