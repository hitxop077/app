package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class zzi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzi> CREATOR;
    public final long njNibPNp;
    public final int vo5p9AUA;

    static {
        new zzi(0L, 0);
        new zzi(31556889864403199L, 999999999);
        new zzi(-31557014167219200L, 0);
        CREATOR = new N5eB4Pb();
    }

    public zzi(long j10, int i10) {
        if (j10 < -31557014167219200L || j10 > 31556889864403199L) {
            throw new cfjx7a8d.N1vNRFSd("Instant exceeds minimum or maximum instant");
        }
        this.njNibPNp = j10;
        if (i10 < 0 || i10 > 999999999) {
            throw new cfjx7a8d.N1vNRFSd("Nano adjustment should be in the range 0 to 999,999,999");
        }
        this.vo5p9AUA = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzi)) {
            return false;
        }
        zzi zziVar = (zzi) obj;
        return this.njNibPNp == zziVar.njNibPNp && this.vo5p9AUA == zziVar.vo5p9AUA;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.njNibPNp), Integer.valueOf(this.vo5p9AUA));
    }

    public final long qLLw0g() {
        long j10 = this.njNibPNp;
        int i10 = this.vo5p9AUA / 1000000;
        if (j10 < 0 && i10 > 0) {
            j10++;
            i10 -= 1000;
        }
        return ZnYtB8l.aXYSYCVY(j10, 1000L) + ((long) i10);
    }

    public final String toString() {
        return "ParcelableInstant{epochSecond=" + this.njNibPNp + ", nanosOfSecond=" + this.vo5p9AUA + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        long j10 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 1, j10);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
