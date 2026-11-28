package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import ngz1rm.VI3TfJlk;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PolygonOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PolygonOptions> CREATOR = new VI3TfJlk();
    public boolean dNE3s;
    public float fdmP9GD;
    public float gmzPK;
    public int i2VlO;
    public final List njNibPNp;
    public boolean pz7TsV;
    public final List vo5p9AUA;
    public boolean vskcqLTQ;
    public int xINpNt2d;
    public int zYD7SXW6;
    public List zigsCJW;

    public PolygonOptions(List list, List list2, float f10, int i10, int i11, float f11, boolean z10, boolean z11, boolean z12, int i12, List list3) {
        this.njNibPNp = list;
        this.vo5p9AUA = list2;
        this.gmzPK = f10;
        this.zYD7SXW6 = i10;
        this.xINpNt2d = i11;
        this.fdmP9GD = f11;
        this.vskcqLTQ = z10;
        this.pz7TsV = z11;
        this.dNE3s = z12;
        this.i2VlO = i12;
        this.zigsCJW = list3;
    }

    public float aB0u11() {
        return this.fdmP9GD;
    }

    public int egsKh() {
        return this.i2VlO;
    }

    public List fIz14cTt() {
        return this.zigsCJW;
    }

    public boolean hLnhOuCL() {
        return this.vskcqLTQ;
    }

    public boolean mtvoSHYx() {
        return this.pz7TsV;
    }

    public List q1ORKN() {
        return this.njNibPNp;
    }

    public int qLLw0g() {
        return this.xINpNt2d;
    }

    public boolean vY04b() {
        return this.dNE3s;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.jdF33N(parcel, 2, q1ORKN(), false);
        AAnYcst.rtsRj(parcel, 3, this.vo5p9AUA, false);
        AAnYcst.qLLw0g(parcel, 4, zlPyDfl());
        AAnYcst.yxejkub(parcel, 5, yxejkub());
        AAnYcst.yxejkub(parcel, 6, qLLw0g());
        AAnYcst.qLLw0g(parcel, 7, aB0u11());
        AAnYcst.eLbhX59K(parcel, 8, hLnhOuCL());
        AAnYcst.eLbhX59K(parcel, 9, mtvoSHYx());
        AAnYcst.eLbhX59K(parcel, 10, vY04b());
        AAnYcst.yxejkub(parcel, 11, egsKh());
        AAnYcst.jdF33N(parcel, 12, fIz14cTt(), false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.zYD7SXW6;
    }

    public float zlPyDfl() {
        return this.gmzPK;
    }
}
