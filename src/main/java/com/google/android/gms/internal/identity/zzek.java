package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Locale;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzek extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzek> CREATOR = new ECK8f();
    public final int dNE3s;
    public final float fdmP9GD;
    public final short gmzPK;
    public final String njNibPNp;
    public final int pz7TsV;
    public final long vo5p9AUA;
    public final int vskcqLTQ;
    public final double xINpNt2d;
    public final double zYD7SXW6;

    public zzek(String str, int i10, short s10, double d10, double d11, float f10, long j10, int i11, int i12) {
        if (str == null || str.length() > 100) {
            throw new IllegalArgumentException("requestId is null or too long: ".concat(String.valueOf(str)));
        }
        if (f10 <= 0.0f) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(f10).length() + 16);
            sb2.append("invalid radius: ");
            sb2.append(f10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (d10 > 90.0d || d10 < -90.0d) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(d10).length() + 18);
            sb3.append("invalid latitude: ");
            sb3.append(d10);
            throw new IllegalArgumentException(sb3.toString());
        }
        if (d11 > 180.0d || d11 < -180.0d) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(d11).length() + 19);
            sb4.append("invalid longitude: ");
            sb4.append(d11);
            throw new IllegalArgumentException(sb4.toString());
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            StringBuilder sb5 = new StringBuilder(String.valueOf(i10).length() + 35);
            sb5.append("No supported transition specified: ");
            sb5.append(i10);
            throw new IllegalArgumentException(sb5.toString());
        }
        this.gmzPK = s10;
        this.njNibPNp = str;
        this.zYD7SXW6 = d10;
        this.xINpNt2d = d11;
        this.fdmP9GD = f10;
        this.vo5p9AUA = j10;
        this.vskcqLTQ = i13;
        this.pz7TsV = i11;
        this.dNE3s = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzek) {
            zzek zzekVar = (zzek) obj;
            if (this.fdmP9GD == zzekVar.fdmP9GD && this.zYD7SXW6 == zzekVar.zYD7SXW6 && this.xINpNt2d == zzekVar.xINpNt2d && this.gmzPK == zzekVar.gmzPK && this.vskcqLTQ == zzekVar.vskcqLTQ) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.zYD7SXW6);
        long j10 = jDoubleToLongBits ^ (jDoubleToLongBits >>> 32);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.xINpNt2d);
        return ((((((((((int) j10) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + Float.floatToIntBits(this.fdmP9GD)) * 31) + this.gmzPK) * 31) + this.vskcqLTQ;
    }

    public final String toString() {
        String str;
        short s10 = this.gmzPK;
        Locale locale = Locale.US;
        if (s10 != -1) {
            str = s10 != 1 ? "UNKNOWN" : "CIRCLE";
        } else {
            str = "INVALID";
        }
        return String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", str, this.njNibPNp.replaceAll("\\p{C}", "?"), Integer.valueOf(this.vskcqLTQ), Double.valueOf(this.zYD7SXW6), Double.valueOf(this.xINpNt2d), Float.valueOf(this.fdmP9GD), Integer.valueOf(this.pz7TsV / 1000), Integer.valueOf(this.dNE3s), Long.valueOf(this.vo5p9AUA));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, str, false);
        AAnYcst.oyaOvpOs(parcel, 2, this.vo5p9AUA);
        AAnYcst.eImdmIyv(parcel, 3, this.gmzPK);
        AAnYcst.rjljd6i(parcel, 4, this.zYD7SXW6);
        AAnYcst.rjljd6i(parcel, 5, this.xINpNt2d);
        AAnYcst.qLLw0g(parcel, 6, this.fdmP9GD);
        AAnYcst.yxejkub(parcel, 7, this.vskcqLTQ);
        AAnYcst.yxejkub(parcel, 8, this.pz7TsV);
        AAnYcst.yxejkub(parcel, 9, this.dNE3s);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
