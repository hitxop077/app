package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new ZTkvew3();
    public final boolean gmzPK;
    public final int njNibPNp;
    public final boolean vo5p9AUA;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    public RootTelemetryConfiguration(int i10, boolean z10, boolean z11, int i11, int i12) {
        this.njNibPNp = i10;
        this.vo5p9AUA = z10;
        this.gmzPK = z11;
        this.zYD7SXW6 = i11;
        this.xINpNt2d = i12;
    }

    public boolean egsKh() {
        return this.gmzPK;
    }

    public int fIz14cTt() {
        return this.njNibPNp;
    }

    public int q1ORKN() {
        return this.xINpNt2d;
    }

    public int qLLw0g() {
        return this.zYD7SXW6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, fIz14cTt());
        yp21t1.AAnYcst.eLbhX59K(parcel, 2, yxejkub());
        yp21t1.AAnYcst.eLbhX59K(parcel, 3, egsKh());
        yp21t1.AAnYcst.yxejkub(parcel, 4, qLLw0g());
        yp21t1.AAnYcst.yxejkub(parcel, 5, q1ORKN());
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public boolean yxejkub() {
        return this.vo5p9AUA;
    }
}
