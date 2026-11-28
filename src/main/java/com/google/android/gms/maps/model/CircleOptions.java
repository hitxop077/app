package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import ngz1rm.GU39Hcg;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CircleOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CircleOptions> CREATOR = new GU39Hcg();
    public List dNE3s;
    public float fdmP9GD;
    public float gmzPK;
    public LatLng njNibPNp;
    public boolean pz7TsV;
    public double vo5p9AUA;
    public boolean vskcqLTQ;
    public int xINpNt2d;
    public int zYD7SXW6;

    public CircleOptions(LatLng latLng, double d10, float f10, int i10, int i11, float f11, boolean z10, boolean z11, List list) {
        this.njNibPNp = latLng;
        this.vo5p9AUA = d10;
        this.gmzPK = f10;
        this.zYD7SXW6 = i10;
        this.xINpNt2d = i11;
        this.fdmP9GD = f11;
        this.vskcqLTQ = z10;
        this.pz7TsV = z11;
        this.dNE3s = list;
    }

    public float aB0u11() {
        return this.fdmP9GD;
    }

    public int egsKh() {
        return this.zYD7SXW6;
    }

    public List fIz14cTt() {
        return this.dNE3s;
    }

    public boolean mtvoSHYx() {
        return this.vskcqLTQ;
    }

    public int q1ORKN() {
        return this.xINpNt2d;
    }

    public LatLng qLLw0g() {
        return this.njNibPNp;
    }

    public boolean vY04b() {
        return this.pz7TsV;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 2, qLLw0g(), i10, false);
        AAnYcst.rjljd6i(parcel, 3, yxejkub());
        AAnYcst.qLLw0g(parcel, 4, zlPyDfl());
        AAnYcst.yxejkub(parcel, 5, egsKh());
        AAnYcst.yxejkub(parcel, 6, q1ORKN());
        AAnYcst.qLLw0g(parcel, 7, aB0u11());
        AAnYcst.eLbhX59K(parcel, 8, mtvoSHYx());
        AAnYcst.eLbhX59K(parcel, 9, vY04b());
        AAnYcst.jdF33N(parcel, 10, fIz14cTt(), false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public double yxejkub() {
        return this.vo5p9AUA;
    }

    public float zlPyDfl() {
        return this.gmzPK;
    }
}
