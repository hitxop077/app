package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import i19vi2zz.AAnYcst;
import ngz1rm.MY3jR;
import ngz1rm.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MarkerOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MarkerOptions> CREATOR = new VVpVRy();
    public float bBHqyf;
    public float ca3iT;
    public boolean dNE3s;
    public float fdmP9GD;
    public String gmzPK;
    public float i2VlO;
    public LatLng njNibPNp;
    public boolean pz7TsV;
    public String vo5p9AUA;
    public boolean vskcqLTQ;
    public float xINpNt2d;
    public float xnFvJEz;
    public MY3jR zYD7SXW6;
    public float zigsCJW;

    public MarkerOptions(LatLng latLng, String str, String str2, IBinder iBinder, float f10, float f11, boolean z10, boolean z11, boolean z12, float f12, float f13, float f14, float f15, float f16) {
        this.xINpNt2d = 0.5f;
        this.fdmP9GD = 1.0f;
        this.pz7TsV = true;
        this.dNE3s = false;
        this.i2VlO = 0.0f;
        this.zigsCJW = 0.5f;
        this.ca3iT = 0.0f;
        this.bBHqyf = 1.0f;
        this.njNibPNp = latLng;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        if (iBinder == null) {
            this.zYD7SXW6 = null;
        } else {
            this.zYD7SXW6 = new MY3jR(AAnYcst.MY3jR.ouycaSm(iBinder));
        }
        this.xINpNt2d = f10;
        this.fdmP9GD = f11;
        this.vskcqLTQ = z10;
        this.pz7TsV = z11;
        this.dNE3s = z12;
        this.i2VlO = f12;
        this.zigsCJW = f13;
        this.ca3iT = f14;
        this.bBHqyf = f15;
        this.xnFvJEz = f16;
    }

    public float aB0u11() {
        return this.i2VlO;
    }

    public float egsKh() {
        return this.zigsCJW;
    }

    public float fIz14cTt() {
        return this.ca3iT;
    }

    public float hLnhOuCL() {
        return this.xnFvJEz;
    }

    public boolean kD6QDVn() {
        return this.vskcqLTQ;
    }

    public boolean m9CVKvQy() {
        return this.dNE3s;
    }

    public String mtvoSHYx() {
        return this.vo5p9AUA;
    }

    public float q1ORKN() {
        return this.xINpNt2d;
    }

    public float qLLw0g() {
        return this.bBHqyf;
    }

    public boolean sjlceay() {
        return this.pz7TsV;
    }

    public String vY04b() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, zlPyDfl(), i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 3, mtvoSHYx(), false);
        yp21t1.AAnYcst.mK94T(parcel, 4, vY04b(), false);
        MY3jR mY3jR = this.zYD7SXW6;
        yp21t1.AAnYcst.uYRSwDm(parcel, 5, mY3jR == null ? null : mY3jR.eszJ2B0a().asBinder(), false);
        yp21t1.AAnYcst.qLLw0g(parcel, 6, q1ORKN());
        yp21t1.AAnYcst.qLLw0g(parcel, 7, yxejkub());
        yp21t1.AAnYcst.eLbhX59K(parcel, 8, kD6QDVn());
        yp21t1.AAnYcst.eLbhX59K(parcel, 9, sjlceay());
        yp21t1.AAnYcst.eLbhX59K(parcel, 10, m9CVKvQy());
        yp21t1.AAnYcst.qLLw0g(parcel, 11, aB0u11());
        yp21t1.AAnYcst.qLLw0g(parcel, 12, egsKh());
        yp21t1.AAnYcst.qLLw0g(parcel, 13, fIz14cTt());
        yp21t1.AAnYcst.qLLw0g(parcel, 14, qLLw0g());
        yp21t1.AAnYcst.qLLw0g(parcel, 15, hLnhOuCL());
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public float yxejkub() {
        return this.fdmP9GD;
    }

    public LatLng zlPyDfl() {
        return this.njNibPNp;
    }
}
