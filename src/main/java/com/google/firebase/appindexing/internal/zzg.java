package com.google.firebase.appindexing.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p459p.HicDZW;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzg extends AbstractSafeParcelable {
    public final int njNibPNp;
    public static final zzg vo5p9AUA = new zzg(1);
    public static final zzg gmzPK = new zzg(2);
    public static final zzg zYD7SXW6 = new zzg(3);
    public static final Parcelable.Creator<zzg> CREATOR = new HicDZW();

    public zzg(int i10) {
        this.njNibPNp = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
