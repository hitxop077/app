package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import ngz1rm.SFMiYa;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PatternItem extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PatternItem> CREATOR = new SFMiYa();
    public final int njNibPNp;
    public final Float vo5p9AUA;

    public PatternItem(int i10, Float f10) {
        boolean z10 = true;
        if (i10 != 1 && (f10 == null || f10.floatValue() < 0.0f)) {
            z10 = false;
        }
        VVpVRy.aXYSYCVY(z10, "Invalid PatternItem: type=" + i10 + " length=" + f10);
        this.njNibPNp = i10;
        this.vo5p9AUA = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PatternItem)) {
            return false;
        }
        PatternItem patternItem = (PatternItem) obj;
        return this.njNibPNp == patternItem.njNibPNp && Lx1jI.eszJ2B0a(this.vo5p9AUA, patternItem.vo5p9AUA);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), this.vo5p9AUA);
    }

    public String toString() {
        return "[PatternItem: type=" + this.njNibPNp + " length=" + this.vo5p9AUA + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 2, this.njNibPNp);
        AAnYcst.uTIfLNK0(parcel, 3, this.vo5p9AUA, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
