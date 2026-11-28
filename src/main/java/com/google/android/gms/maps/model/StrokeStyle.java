package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import ngz1rm.H8UuVVi;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class StrokeStyle extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StrokeStyle> CREATOR = new H8UuVVi();
    public final int gmzPK;
    public final float njNibPNp;
    public final int vo5p9AUA;
    public final StampStyle xINpNt2d;
    public final boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public int aXYSYCVY;
        public int eLbhX59K;
        public float eszJ2B0a;
        public StampStyle ivfTYNl;
        public boolean zDWsfFRp;

        public MY3jR(StrokeStyle strokeStyle) {
            this.eszJ2B0a = strokeStyle.yxejkub();
            Pair pairEgsKh = strokeStyle.egsKh();
            this.aXYSYCVY = ((Integer) pairEgsKh.first).intValue();
            this.eLbhX59K = ((Integer) pairEgsKh.second).intValue();
            this.zDWsfFRp = strokeStyle.q1ORKN();
            this.ivfTYNl = strokeStyle.qLLw0g();
        }

        public final MY3jR aXYSYCVY(boolean z10) {
            this.zDWsfFRp = z10;
            return this;
        }

        public final MY3jR eLbhX59K(float f10) {
            this.eszJ2B0a = f10;
            return this;
        }

        public StrokeStyle eszJ2B0a() {
            return new StrokeStyle(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
        }
    }

    public StrokeStyle(float f10, int i10, int i11, boolean z10, StampStyle stampStyle) {
        this.njNibPNp = f10;
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = stampStyle;
    }

    public final Pair egsKh() {
        return new Pair(Integer.valueOf(this.vo5p9AUA), Integer.valueOf(this.gmzPK));
    }

    public boolean q1ORKN() {
        return this.zYD7SXW6;
    }

    public StampStyle qLLw0g() {
        return this.xINpNt2d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.qLLw0g(parcel, 2, this.njNibPNp);
        AAnYcst.yxejkub(parcel, 3, this.vo5p9AUA);
        AAnYcst.yxejkub(parcel, 4, this.gmzPK);
        AAnYcst.eLbhX59K(parcel, 5, q1ORKN());
        AAnYcst.c1pvtY(parcel, 6, qLLw0g(), i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final float yxejkub() {
        return this.njNibPNp;
    }
}
