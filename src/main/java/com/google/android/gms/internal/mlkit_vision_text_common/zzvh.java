package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzvh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzvh> CREATOR = new OlbvI();
    public final String fdmP9GD;
    public final String gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;
    public final boolean vskcqLTQ;
    public final int xINpNt2d;
    public final boolean zYD7SXW6;

    public zzvh(String str, String str2, String str3, boolean z10, int i10, String str4, boolean z11) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
        this.fdmP9GD = str4;
        this.xINpNt2d = i10;
        this.zYD7SXW6 = z10;
        this.vskcqLTQ = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, str, false);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 4, this.zYD7SXW6);
        yp21t1.AAnYcst.yxejkub(parcel, 5, this.xINpNt2d);
        yp21t1.AAnYcst.mK94T(parcel, 6, this.fdmP9GD, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 7, this.vskcqLTQ);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
