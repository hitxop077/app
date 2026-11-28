package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import ngz1rm.Gyx10a;
import p497q7.SFMiYa;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PolylineOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PolylineOptions> CREATOR = new Gyx10a();
    public List ca3iT;
    public Cap dNE3s;
    public boolean fdmP9GD;
    public int gmzPK;
    public int i2VlO;
    public final List njNibPNp;
    public Cap pz7TsV;
    public float vo5p9AUA;
    public boolean vskcqLTQ;
    public boolean xINpNt2d;
    public float zYD7SXW6;
    public List zigsCJW;

    public PolylineOptions(List list, float f10, int i10, float f11, boolean z10, boolean z11, boolean z12, Cap cap, Cap cap2, int i11, List list2, List list3) {
        this.vo5p9AUA = 10.0f;
        this.gmzPK = SFMiYa.QR_KEY_BLACK;
        this.zYD7SXW6 = 0.0f;
        this.xINpNt2d = true;
        this.fdmP9GD = false;
        this.vskcqLTQ = false;
        this.pz7TsV = new ButtCap();
        this.dNE3s = new ButtCap();
        this.i2VlO = 0;
        this.zigsCJW = null;
        this.ca3iT = new ArrayList();
        this.njNibPNp = list;
        this.vo5p9AUA = f10;
        this.gmzPK = i10;
        this.zYD7SXW6 = f11;
        this.xINpNt2d = z10;
        this.fdmP9GD = z11;
        this.vskcqLTQ = z12;
        if (cap != null) {
            this.pz7TsV = cap;
        }
        if (cap2 != null) {
            this.dNE3s = cap2;
        }
        this.i2VlO = i11;
        this.zigsCJW = list2;
        if (list3 != null) {
            this.ca3iT = list3;
        }
    }

    public float aB0u11() {
        return this.vo5p9AUA;
    }

    public List egsKh() {
        return this.zigsCJW;
    }

    public List fIz14cTt() {
        return this.njNibPNp;
    }

    public boolean hLnhOuCL() {
        return this.fdmP9GD;
    }

    public boolean kD6QDVn() {
        return this.xINpNt2d;
    }

    public boolean mtvoSHYx() {
        return this.vskcqLTQ;
    }

    public Cap q1ORKN() {
        return this.dNE3s.qLLw0g();
    }

    public int qLLw0g() {
        return this.gmzPK;
    }

    public float vY04b() {
        return this.zYD7SXW6;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.jdF33N(parcel, 2, fIz14cTt(), false);
        AAnYcst.qLLw0g(parcel, 3, aB0u11());
        AAnYcst.yxejkub(parcel, 4, qLLw0g());
        AAnYcst.qLLw0g(parcel, 5, vY04b());
        AAnYcst.eLbhX59K(parcel, 6, kD6QDVn());
        AAnYcst.eLbhX59K(parcel, 7, hLnhOuCL());
        AAnYcst.eLbhX59K(parcel, 8, mtvoSHYx());
        AAnYcst.c1pvtY(parcel, 9, zlPyDfl(), i10, false);
        AAnYcst.c1pvtY(parcel, 10, q1ORKN(), i10, false);
        AAnYcst.yxejkub(parcel, 11, yxejkub());
        AAnYcst.jdF33N(parcel, 12, egsKh(), false);
        ArrayList arrayList = new ArrayList(this.ca3iT.size());
        for (StyleSpan styleSpan : this.ca3iT) {
            StrokeStyle.MY3jR mY3jR = new StrokeStyle.MY3jR(styleSpan.q1ORKN());
            mY3jR.eLbhX59K(this.vo5p9AUA);
            mY3jR.aXYSYCVY(this.xINpNt2d);
            arrayList.add(new StyleSpan(mY3jR.eszJ2B0a(), styleSpan.qLLw0g()));
        }
        AAnYcst.jdF33N(parcel, 13, arrayList, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.i2VlO;
    }

    public Cap zlPyDfl() {
        return this.pz7TsV.qLLw0g();
    }
}
