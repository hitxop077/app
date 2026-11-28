package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import pdtz1zs.Gyx10a;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CredentialsData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CredentialsData> CREATOR = new Gyx10a();
    public final String njNibPNp;
    public final String vo5p9AUA;

    public CredentialsData(String str, String str2) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CredentialsData)) {
            return false;
        }
        CredentialsData credentialsData = (CredentialsData) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, credentialsData.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, credentialsData.vo5p9AUA);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA);
    }

    public String q1ORKN() {
        return this.vo5p9AUA;
    }

    public String qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, qLLw0g(), false);
        AAnYcst.mK94T(parcel, 2, q1ORKN(), false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
