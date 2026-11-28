package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import ngz1rm.MY3jR;
import ngz1rm.W7Cnq5;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Cap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Cap> CREATOR = new W7Cnq5();
    public final Float gmzPK;
    public final int njNibPNp;
    public final MY3jR vo5p9AUA;

    public Cap(int i10) {
        this(i10, (MY3jR) null, (Float) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cap)) {
            return false;
        }
        Cap cap = (Cap) obj;
        return this.njNibPNp == cap.njNibPNp && Lx1jI.eszJ2B0a(this.vo5p9AUA, cap.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, cap.gmzPK);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), this.vo5p9AUA, this.gmzPK);
    }

    public final Cap qLLw0g() {
        int i10 = this.njNibPNp;
        if (i10 == 0) {
            return new ButtCap();
        }
        if (i10 == 1) {
            return new SquareCap();
        }
        if (i10 == 2) {
            return new RoundCap();
        }
        if (i10 != 3) {
            return this;
        }
        VVpVRy.jAM6dcNA(this.vo5p9AUA != null, "bitmapDescriptor must not be null");
        VVpVRy.jAM6dcNA(this.gmzPK != null, "bitmapRefWidth must not be null");
        return new CustomCap(this.vo5p9AUA, this.gmzPK.floatValue());
    }

    public String toString() {
        return "[Cap: type=" + this.njNibPNp + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 2, this.njNibPNp);
        MY3jR mY3jR = this.vo5p9AUA;
        AAnYcst.uYRSwDm(parcel, 3, mY3jR == null ? null : mY3jR.eszJ2B0a().asBinder(), false);
        AAnYcst.uTIfLNK0(parcel, 4, this.gmzPK, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public Cap(int i10, IBinder iBinder, Float f10) {
        this(i10, iBinder == null ? null : new MY3jR(i19vi2zz.AAnYcst.MY3jR.ouycaSm(iBinder)), f10);
    }

    public Cap(int i10, MY3jR mY3jR, Float f10) {
        boolean z10 = true;
        boolean z11 = f10 != null && f10.floatValue() > 0.0f;
        if (i10 == 3) {
            z10 = mY3jR != null && z11;
            i10 = 3;
        }
        VVpVRy.aXYSYCVY(z10, String.format("Invalid Cap: type=%s bitmapDescriptor=%s bitmapRefWidth=%s", Integer.valueOf(i10), mY3jR, f10));
        this.njNibPNp = i10;
        this.vo5p9AUA = mY3jR;
        this.gmzPK = f10;
    }

    public Cap(MY3jR mY3jR, float f10) {
        this(3, mY3jR, Float.valueOf(f10));
    }
}
