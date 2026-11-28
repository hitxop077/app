package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import i19vi2zz.AAnYcst;
import ngz1rm.HicDZW;
import ngz1rm.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GroundOverlayOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GroundOverlayOptions> CREATOR = new HicDZW();
    public boolean ca3iT;
    public float dNE3s;
    public float fdmP9GD;
    public float gmzPK;
    public float i2VlO;
    public MY3jR njNibPNp;
    public boolean pz7TsV;
    public LatLng vo5p9AUA;
    public float vskcqLTQ;
    public LatLngBounds xINpNt2d;
    public float zYD7SXW6;
    public float zigsCJW;

    public GroundOverlayOptions(IBinder iBinder, LatLng latLng, float f10, float f11, LatLngBounds latLngBounds, float f12, float f13, boolean z10, float f14, float f15, float f16, boolean z11) {
        this.pz7TsV = true;
        this.dNE3s = 0.0f;
        this.i2VlO = 0.5f;
        this.zigsCJW = 0.5f;
        this.ca3iT = false;
        this.njNibPNp = new MY3jR(AAnYcst.MY3jR.ouycaSm(iBinder));
        this.vo5p9AUA = latLng;
        this.gmzPK = f10;
        this.zYD7SXW6 = f11;
        this.xINpNt2d = latLngBounds;
        this.fdmP9GD = f12;
        this.vskcqLTQ = f13;
        this.pz7TsV = z10;
        this.dNE3s = f14;
        this.i2VlO = f15;
        this.zigsCJW = f16;
        this.ca3iT = z11;
    }

    public float aB0u11() {
        return this.dNE3s;
    }

    public LatLngBounds egsKh() {
        return this.xINpNt2d;
    }

    public float fIz14cTt() {
        return this.zYD7SXW6;
    }

    public boolean hLnhOuCL() {
        return this.ca3iT;
    }

    public boolean kD6QDVn() {
        return this.pz7TsV;
    }

    public float mtvoSHYx() {
        return this.vskcqLTQ;
    }

    public float q1ORKN() {
        return this.zigsCJW;
    }

    public float qLLw0g() {
        return this.i2VlO;
    }

    public float vY04b() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.uYRSwDm(parcel, 2, this.njNibPNp.eszJ2B0a().asBinder(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, zlPyDfl(), i10, false);
        yp21t1.AAnYcst.qLLw0g(parcel, 4, vY04b());
        yp21t1.AAnYcst.qLLw0g(parcel, 5, fIz14cTt());
        yp21t1.AAnYcst.c1pvtY(parcel, 6, egsKh(), i10, false);
        yp21t1.AAnYcst.qLLw0g(parcel, 7, yxejkub());
        yp21t1.AAnYcst.qLLw0g(parcel, 8, mtvoSHYx());
        yp21t1.AAnYcst.eLbhX59K(parcel, 9, kD6QDVn());
        yp21t1.AAnYcst.qLLw0g(parcel, 10, aB0u11());
        yp21t1.AAnYcst.qLLw0g(parcel, 11, qLLw0g());
        yp21t1.AAnYcst.qLLw0g(parcel, 12, q1ORKN());
        yp21t1.AAnYcst.eLbhX59K(parcel, 13, hLnhOuCL());
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public float yxejkub() {
        return this.fdmP9GD;
    }

    public LatLng zlPyDfl() {
        return this.vo5p9AUA;
    }
}
