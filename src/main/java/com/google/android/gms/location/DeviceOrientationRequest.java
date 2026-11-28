package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.identity.ZnYtB8l;
import f5zilcb.Lx1jI;
import g2e9ul.I1KGSb0S;
import kotlin.jvm.internal.LongCompanionObject;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class DeviceOrientationRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DeviceOrientationRequest> CREATOR = new I1KGSb0S();
    public final long njNibPNp;
    public final boolean vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final boolean aXYSYCVY = false;
        public long eszJ2B0a;

        public MY3jR(long j10) {
            aXYSYCVY(j10);
        }

        public MY3jR aXYSYCVY(long j10) {
            boolean z10 = false;
            if (j10 >= 0 && j10 < LongCompanionObject.MAX_VALUE) {
                z10 = true;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 102);
            sb2.append("Invalid interval: ");
            sb2.append(j10);
            sb2.append(" should be greater than or equal to 0. Note: Long.MAX_VALUE is not a valid interval.");
            ZnYtB8l.aXYSYCVY(z10, sb2.toString());
            this.eszJ2B0a = j10;
            return this;
        }

        public DeviceOrientationRequest eszJ2B0a() {
            return new DeviceOrientationRequest(this.eszJ2B0a, this.aXYSYCVY);
        }
    }

    public DeviceOrientationRequest(long j10, boolean z10) {
        this.njNibPNp = j10;
        this.vo5p9AUA = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceOrientationRequest)) {
            return false;
        }
        DeviceOrientationRequest deviceOrientationRequest = (DeviceOrientationRequest) obj;
        return this.njNibPNp == deviceOrientationRequest.njNibPNp && this.vo5p9AUA == deviceOrientationRequest.vo5p9AUA;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Long.valueOf(this.njNibPNp), Boolean.valueOf(this.vo5p9AUA));
    }

    public long qLLw0g() {
        return this.njNibPNp;
    }

    public String toString() {
        long j10 = this.njNibPNp;
        int length = String.valueOf(j10).length();
        String str = true != this.vo5p9AUA ? "" : ", withVelocity";
        StringBuilder sb2 = new StringBuilder(length + 46 + str.length() + 1);
        sb2.append("DeviceOrientationRequest[samplingPeriodMicros=");
        sb2.append(j10);
        sb2.append(str);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.oyaOvpOs(parcel, 2, qLLw0g());
        AAnYcst.eLbhX59K(parcel, 6, this.vo5p9AUA);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
