package com.google.android.gms.internal.mlkit_vision_text_common;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzvj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzvj> CREATOR = new J4GSBH();
    public final List gmzPK;
    public final String njNibPNp;
    public final Rect vo5p9AUA;
    public final float xINpNt2d;
    public final float zYD7SXW6;

    public zzvj(String str, Rect rect, List list, float f10, float f11) {
        this.njNibPNp = str;
        this.vo5p9AUA = rect;
        this.gmzPK = list;
        this.zYD7SXW6 = f10;
        this.xINpNt2d = f11;
    }

    public final String egsKh() {
        return this.njNibPNp;
    }

    public final List fIz14cTt() {
        return this.gmzPK;
    }

    public final float q1ORKN() {
        return this.zYD7SXW6;
    }

    public final float qLLw0g() {
        return this.xINpNt2d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, str, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        yp21t1.AAnYcst.jdF33N(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.qLLw0g(parcel, 4, this.zYD7SXW6);
        yp21t1.AAnYcst.qLLw0g(parcel, 5, this.xINpNt2d);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final Rect yxejkub() {
        return this.vo5p9AUA;
    }
}
