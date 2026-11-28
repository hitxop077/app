package com.google.android.gms.internal.mlkit_vision_text_common;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzvd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzvd> CREATOR = new WYXH6d();
    public final float fdmP9GD;
    public final List gmzPK;
    public final String njNibPNp;
    public final Rect vo5p9AUA;
    public final float vskcqLTQ;
    public final List xINpNt2d;
    public final String zYD7SXW6;

    public zzvd(String str, Rect rect, List list, String str2, List list2, float f10, float f11) {
        this.njNibPNp = str;
        this.vo5p9AUA = rect;
        this.gmzPK = list;
        this.zYD7SXW6 = str2;
        this.xINpNt2d = list2;
        this.fdmP9GD = f10;
        this.vskcqLTQ = f11;
    }

    public final List aB0u11() {
        return this.xINpNt2d;
    }

    public final String egsKh() {
        return this.zYD7SXW6;
    }

    public final String fIz14cTt() {
        return this.njNibPNp;
    }

    public final float q1ORKN() {
        return this.fdmP9GD;
    }

    public final float qLLw0g() {
        return this.vskcqLTQ;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, str, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        yp21t1.AAnYcst.jdF33N(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.mK94T(parcel, 4, this.zYD7SXW6, false);
        yp21t1.AAnYcst.jdF33N(parcel, 5, this.xINpNt2d, false);
        yp21t1.AAnYcst.qLLw0g(parcel, 6, this.fdmP9GD);
        yp21t1.AAnYcst.qLLw0g(parcel, 7, this.vskcqLTQ);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final Rect yxejkub() {
        return this.vo5p9AUA;
    }

    public final List zlPyDfl() {
        return this.gmzPK;
    }
}
