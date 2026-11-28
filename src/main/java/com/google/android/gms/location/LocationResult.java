package com.google.android.gms.location;

import android.location.Location;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import g2e9ul.NUIvmoc;
import g2e9ul.SFMiYa;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LocationResult extends AbstractSafeParcelable implements ReflectedParcelable {
    public final List njNibPNp;
    public static final List vo5p9AUA = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<LocationResult> CREATOR = new SFMiYa();

    public LocationResult(List list) {
        this.njNibPNp = list;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        if (Build.VERSION.SDK_INT >= 31) {
            return this.njNibPNp.equals(locationResult.njNibPNp);
        }
        if (this.njNibPNp.size() != locationResult.njNibPNp.size()) {
            return false;
        }
        Iterator it2 = locationResult.njNibPNp.iterator();
        for (Location location : this.njNibPNp) {
            Location location2 = (Location) it2.next();
            if (Double.compare(location.getLatitude(), location2.getLatitude()) != 0 || Double.compare(location.getLongitude(), location2.getLongitude()) != 0 || location.getTime() != location2.getTime() || location.getElapsedRealtimeNanos() != location2.getElapsedRealtimeNanos() || !Lx1jI.eszJ2B0a(location.getProvider(), location2.getProvider())) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp);
    }

    public List q1ORKN() {
        return this.njNibPNp;
    }

    public Location qLLw0g() {
        int size = this.njNibPNp.size();
        if (size == 0) {
            return null;
        }
        return (Location) this.njNibPNp.get(size - 1);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LocationResult");
        DecimalFormat decimalFormat = NUIvmoc.eszJ2B0a;
        List list = this.njNibPNp;
        sb2.ensureCapacity(list.size() * 100);
        sb2.append("[");
        Iterator it2 = list.iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            NUIvmoc.eszJ2B0a((Location) it2.next(), sb2);
            sb2.append(", ");
            z10 = true;
        }
        if (z10) {
            sb2.setLength(sb2.length() - 2);
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.jdF33N(parcel, 1, q1ORKN(), false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
