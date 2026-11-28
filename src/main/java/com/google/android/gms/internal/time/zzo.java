package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new Mck3C6();
    public final int njNibPNp;
    public final long vo5p9AUA;

    public zzo(int i10, long j10) {
        if (i10 != 1) {
            throw new IllegalArgumentException("Invalid ticker type. Refer to @TickerType to see all the valid cases.");
        }
        this.njNibPNp = 1;
        this.vo5p9AUA = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzo)) {
            return false;
        }
        zzo zzoVar = (zzo) obj;
        return this.njNibPNp == zzoVar.njNibPNp && this.vo5p9AUA == zzoVar.vo5p9AUA;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.njNibPNp), Long.valueOf(this.vo5p9AUA));
    }

    public final long q1ORKN() {
        return this.vo5p9AUA;
    }

    public final int qLLw0g() {
        return this.njNibPNp;
    }

    public final String toString() {
        return "ParcelableTicks{tickerType=" + this.njNibPNp + ", value=" + this.vo5p9AUA + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
