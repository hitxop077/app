package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.DeviceOrientationRequest;
import f5zilcb.Lx1jI;
import java.util.Collections;
import java.util.List;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzh extends AbstractSafeParcelable {
    public final String gmzPK;
    public final DeviceOrientationRequest njNibPNp;
    public final List vo5p9AUA;
    public static final List zYD7SXW6 = Collections.EMPTY_LIST;
    public static final DeviceOrientationRequest xINpNt2d = new DeviceOrientationRequest.MY3jR(20000).eszJ2B0a();
    public static final Parcelable.Creator<zzh> CREATOR = new VaiTyLF();

    public zzh(DeviceOrientationRequest deviceOrientationRequest, List list, String str) {
        this.njNibPNp = deviceOrientationRequest;
        this.vo5p9AUA = list;
        this.gmzPK = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzh)) {
            return false;
        }
        zzh zzhVar = (zzh) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, zzhVar.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, zzhVar.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, zzhVar.gmzPK);
    }

    public final int hashCode() {
        return this.njNibPNp.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.njNibPNp);
        String strValueOf2 = String.valueOf(this.vo5p9AUA);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        String str = this.gmzPK;
        StringBuilder sb2 = new StringBuilder(length + 68 + length2 + 7 + String.valueOf(str).length() + 2);
        sb2.append("DeviceOrientationRequestInternal[deviceOrientationRequest=");
        sb2.append(strValueOf);
        sb2.append(", clients=");
        sb2.append(strValueOf2);
        sb2.append(", tag='");
        sb2.append(str);
        sb2.append("']");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 1, this.njNibPNp, i10, false);
        AAnYcst.jdF33N(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
