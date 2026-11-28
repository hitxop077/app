package com.google.android.gms.internal.icing;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzi> CREATOR = new GAJbYy();
    public final String gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;

    public zzi(String str, String str2, String str3) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
    }

    public final String toString() {
        return String.format("DocumentId[packageName=%s, corpusName=%s, uri=%s]", this.njNibPNp, this.vo5p9AUA, this.gmzPK);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, this.njNibPNp, false);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
