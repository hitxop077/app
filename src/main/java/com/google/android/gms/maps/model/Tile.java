package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import ngz1rm.RkdvoZ;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Tile extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Tile> CREATOR = new RkdvoZ();
    public final byte[] gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;

    public Tile(int i10, int i11, byte[] bArr) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 2, this.njNibPNp);
        AAnYcst.yxejkub(parcel, 3, this.vo5p9AUA);
        AAnYcst.dUI84(parcel, 4, this.gmzPK, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
