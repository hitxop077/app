package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.identity.ZnYtB8l;
import f5zilcb.Lx1jI;
import g2e9ul.RNKsLmd;
import java.util.Arrays;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class DeviceOrientation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DeviceOrientation> CREATOR = new RNKsLmd();
    public final float fdmP9GD;
    public final float gmzPK;
    public final float[] njNibPNp;
    public final float vo5p9AUA;
    public final float vskcqLTQ;
    public final byte xINpNt2d;
    public final long zYD7SXW6;

    public DeviceOrientation(float[] fArr, float f10, float f11, long j10, byte b10, float f12, float f13) {
        aB0u11(fArr);
        ZnYtB8l.eszJ2B0a(f10 >= 0.0f && f10 < 360.0f);
        ZnYtB8l.eszJ2B0a(f11 >= 0.0f && f11 <= 180.0f);
        ZnYtB8l.eszJ2B0a(f13 >= 0.0f && f13 <= 180.0f);
        ZnYtB8l.eszJ2B0a(j10 >= 0);
        this.njNibPNp = fArr;
        this.vo5p9AUA = f10;
        this.gmzPK = f11;
        this.fdmP9GD = f12;
        this.vskcqLTQ = f13;
        this.zYD7SXW6 = j10;
        this.xINpNt2d = (byte) (((byte) (((byte) (b10 | 16)) | 4)) | 8);
    }

    public static void aB0u11(float[] fArr) {
        ZnYtB8l.aXYSYCVY(fArr != null && fArr.length == 4, "Input attitude array should be of length 4.");
        ZnYtB8l.aXYSYCVY((Float.isNaN(fArr[0]) || Float.isNaN(fArr[1]) || Float.isNaN(fArr[2]) || Float.isNaN(fArr[3])) ? false : true, "Input attitude cannot contain NaNs.");
    }

    public float egsKh() {
        return this.vo5p9AUA;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceOrientation)) {
            return false;
        }
        DeviceOrientation deviceOrientation = (DeviceOrientation) obj;
        return Float.compare(this.vo5p9AUA, deviceOrientation.vo5p9AUA) == 0 && Float.compare(this.gmzPK, deviceOrientation.gmzPK) == 0 && (zza() == deviceOrientation.zza() && (!zza() || Float.compare(this.fdmP9GD, deviceOrientation.fdmP9GD) == 0)) && (zlPyDfl() == deviceOrientation.zlPyDfl() && (!zlPyDfl() || Float.compare(q1ORKN(), deviceOrientation.q1ORKN()) == 0)) && this.zYD7SXW6 == deviceOrientation.zYD7SXW6 && Arrays.equals(this.njNibPNp, deviceOrientation.njNibPNp);
    }

    public float fIz14cTt() {
        return this.gmzPK;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Float.valueOf(this.vo5p9AUA), Float.valueOf(this.gmzPK), Float.valueOf(this.vskcqLTQ), Long.valueOf(this.zYD7SXW6), this.njNibPNp, Byte.valueOf(this.xINpNt2d));
    }

    public float q1ORKN() {
        return this.vskcqLTQ;
    }

    public float[] qLLw0g() {
        return (float[]) this.njNibPNp.clone();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceOrientation[");
        sb2.append("attitude=");
        sb2.append(Arrays.toString(this.njNibPNp));
        sb2.append(", headingDegrees=");
        sb2.append(this.vo5p9AUA);
        sb2.append(", headingErrorDegrees=");
        sb2.append(this.gmzPK);
        if (zlPyDfl()) {
            sb2.append(", conservativeHeadingErrorDegrees=");
            sb2.append(this.vskcqLTQ);
        }
        sb2.append(", elapsedRealtimeNs=");
        sb2.append(this.zYD7SXW6);
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.q1ORKN(parcel, 1, qLLw0g(), false);
        AAnYcst.qLLw0g(parcel, 4, egsKh());
        AAnYcst.qLLw0g(parcel, 5, fIz14cTt());
        AAnYcst.oyaOvpOs(parcel, 6, yxejkub());
        AAnYcst.osx7Pl0E(parcel, 7, this.xINpNt2d);
        AAnYcst.qLLw0g(parcel, 8, this.fdmP9GD);
        AAnYcst.qLLw0g(parcel, 9, q1ORKN());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public long yxejkub() {
        return this.zYD7SXW6;
    }

    public boolean zlPyDfl() {
        return (this.xINpNt2d & 64) != 0;
    }

    public final boolean zza() {
        return (this.xINpNt2d & 32) != 0;
    }
}
