package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import mo6arccs.MY3jR;
import pdtz1zs.O5Z56VT6;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzar extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzar> CREATOR = new O5Z56VT6();
    public final zzap njNibPNp;
    public final zzap vo5p9AUA;

    public zzar(zzap zzapVar, zzap zzapVar2) {
        this.njNibPNp = zzapVar;
        this.vo5p9AUA = zzapVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzar)) {
            return false;
        }
        zzar zzarVar = (zzar) obj;
        return MY3jR.osx7Pl0E(this.njNibPNp, zzarVar.njNibPNp) && MY3jR.osx7Pl0E(this.vo5p9AUA, zzarVar.vo5p9AUA);
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 2, this.njNibPNp, i10, false);
        AAnYcst.c1pvtY(parcel, 3, this.vo5p9AUA, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
