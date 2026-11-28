package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.IJQvNt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new IJQvNt();
    public final int[] fdmP9GD;
    public final boolean gmzPK;
    public final RootTelemetryConfiguration njNibPNp;
    public final boolean vo5p9AUA;
    public final int xINpNt2d;
    public final int[] zYD7SXW6;

    public ConnectionTelemetryConfiguration(RootTelemetryConfiguration rootTelemetryConfiguration, boolean z10, boolean z11, int[] iArr, int i10, int[] iArr2) {
        this.njNibPNp = rootTelemetryConfiguration;
        this.vo5p9AUA = z10;
        this.gmzPK = z11;
        this.zYD7SXW6 = iArr;
        this.xINpNt2d = i10;
        this.fdmP9GD = iArr2;
    }

    public boolean egsKh() {
        return this.vo5p9AUA;
    }

    public boolean fIz14cTt() {
        return this.gmzPK;
    }

    public int[] q1ORKN() {
        return this.zYD7SXW6;
    }

    public int qLLw0g() {
        return this.xINpNt2d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, this.njNibPNp, i10, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 2, egsKh());
        yp21t1.AAnYcst.eLbhX59K(parcel, 3, fIz14cTt());
        yp21t1.AAnYcst.mTWLV(parcel, 4, q1ORKN(), false);
        yp21t1.AAnYcst.yxejkub(parcel, 5, qLLw0g());
        yp21t1.AAnYcst.mTWLV(parcel, 6, yxejkub(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int[] yxejkub() {
        return this.fdmP9GD;
    }

    public final RootTelemetryConfiguration zlPyDfl() {
        return this.njNibPNp;
    }
}
