package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import g2e9ul.Lx1jI;
import java.util.Arrays;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LocationAvailability extends AbstractSafeParcelable implements ReflectedParcelable {
    public final long gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final zzal[] xINpNt2d;
    public final int zYD7SXW6;
    public static final LocationAvailability fdmP9GD = new LocationAvailability(0, 1, 1, 0, null, true);
    public static final LocationAvailability vskcqLTQ = new LocationAvailability(1000, 1, 1, 0, null, false);
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new Lx1jI();

    public LocationAvailability(int i10, int i11, int i12, long j10, zzal[] zzalVarArr, boolean z10) {
        this.zYD7SXW6 = i10 < 1000 ? 0 : 1000;
        this.njNibPNp = i11;
        this.vo5p9AUA = i12;
        this.gmzPK = j10;
        this.xINpNt2d = zzalVarArr;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.njNibPNp == locationAvailability.njNibPNp && this.vo5p9AUA == locationAvailability.vo5p9AUA && this.gmzPK == locationAvailability.gmzPK && this.zYD7SXW6 == locationAvailability.zYD7SXW6 && Arrays.equals(this.xINpNt2d, locationAvailability.xINpNt2d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return f5zilcb.Lx1jI.aXYSYCVY(Integer.valueOf(this.zYD7SXW6));
    }

    public boolean qLLw0g() {
        return this.zYD7SXW6 < 1000;
    }

    public String toString() {
        boolean zQLLw0g = qLLw0g();
        StringBuilder sb2 = new StringBuilder(String.valueOf(zQLLw0g).length() + 22);
        sb2.append("LocationAvailability[");
        sb2.append(zQLLw0g);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, i11);
        AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        AAnYcst.oyaOvpOs(parcel, 3, this.gmzPK);
        AAnYcst.yxejkub(parcel, 4, this.zYD7SXW6);
        AAnYcst.wtGiK9b(parcel, 5, this.xINpNt2d, i10, false);
        AAnYcst.eLbhX59K(parcel, 6, qLLw0g());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
