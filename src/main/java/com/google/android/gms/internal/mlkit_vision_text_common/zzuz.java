package com.google.android.gms.internal.mlkit_vision_text_common;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzuz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzuz> CREATOR = new TcrplH();
    public final List gmzPK;
    public final String njNibPNp;
    public final Rect vo5p9AUA;
    public final List xINpNt2d;
    public final String zYD7SXW6;

    public zzuz(String str, Rect rect, List list, String str2, List list2) {
        this.njNibPNp = str;
        this.vo5p9AUA = rect;
        this.gmzPK = list;
        this.zYD7SXW6 = str2;
        this.xINpNt2d = list2;
    }

    public final List egsKh() {
        return this.gmzPK;
    }

    public final List fIz14cTt() {
        return this.xINpNt2d;
    }

    public final String q1ORKN() {
        return this.zYD7SXW6;
    }

    public final Rect qLLw0g() {
        return this.vo5p9AUA;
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
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final String yxejkub() {
        return this.njNibPNp;
    }
}
