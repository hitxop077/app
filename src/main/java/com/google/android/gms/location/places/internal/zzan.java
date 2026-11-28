package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Collections;
import java.util.List;
import ugtyy0.JQAVH;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new JQAVH();
    public final int fdmP9GD;
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final List vskcqLTQ;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    public zzan(int i10, int i11, int i12, int i13, int i14, int i15, List list) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = i13;
        this.xINpNt2d = i14;
        this.fdmP9GD = i15;
        this.vskcqLTQ = Collections.unmodifiableList(list);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        AAnYcst.yxejkub(parcel, 4, this.zYD7SXW6);
        AAnYcst.yxejkub(parcel, 5, this.xINpNt2d);
        AAnYcst.yxejkub(parcel, 6, this.fdmP9GD);
        AAnYcst.jdF33N(parcel, 7, this.vskcqLTQ, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
