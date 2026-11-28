package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zat;
import qkwfhx.GU39Hcg;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zai> CREATOR = new GU39Hcg();
    public final int njNibPNp;
    public final zat vo5p9AUA;

    public zai(int i10, zat zatVar) {
        this.njNibPNp = i10;
        this.vo5p9AUA = zatVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
