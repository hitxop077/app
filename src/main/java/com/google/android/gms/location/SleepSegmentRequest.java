package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import g2e9ul.XR9Xco;
import java.util.List;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SleepSegmentRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SleepSegmentRequest> CREATOR = new XR9Xco();
    public final List njNibPNp;
    public final int vo5p9AUA;

    public SleepSegmentRequest(List list, int i10) {
        this.njNibPNp = list;
        this.vo5p9AUA = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SleepSegmentRequest)) {
            return false;
        }
        SleepSegmentRequest sleepSegmentRequest = (SleepSegmentRequest) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, sleepSegmentRequest.njNibPNp) && this.vo5p9AUA == sleepSegmentRequest.vo5p9AUA;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, Integer.valueOf(this.vo5p9AUA));
    }

    public int qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        VVpVRy.uTIfLNK0(parcel);
        List list = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.jdF33N(parcel, 1, list, false);
        AAnYcst.yxejkub(parcel, 2, qLLw0g());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
