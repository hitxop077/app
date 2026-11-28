package com.google.android.gms.location.places.internal;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Collections;
import java.util.List;
import ugtyy0.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = new AAnYcst();
    public final Uri gmzPK;
    public final List njNibPNp;
    public final String vo5p9AUA;
    public final int xINpNt2d;
    public final float zYD7SXW6;

    public zzai(List list, String str, Uri uri, float f10, int i10) {
        this.njNibPNp = Collections.unmodifiableList(list);
        this.vo5p9AUA = str;
        this.gmzPK = uri;
        this.zYD7SXW6 = f10;
        this.xINpNt2d = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.rJCQt16(parcel, 1, this.njNibPNp, false);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, this.gmzPK, i10, false);
        yp21t1.AAnYcst.qLLw0g(parcel, 4, this.zYD7SXW6);
        yp21t1.AAnYcst.yxejkub(parcel, 5, this.xINpNt2d);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
