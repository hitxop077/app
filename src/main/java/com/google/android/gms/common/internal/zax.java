package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zax> CREATOR = new UvR31Td();
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final Scope[] zYD7SXW6;

    public zax(int i10, int i11, int i12, Scope[] scopeArr) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, i11);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.wtGiK9b(parcel, 4, this.zYD7SXW6, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
