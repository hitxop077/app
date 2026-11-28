package com.google.android.gms.cast.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.ApplicationMetadata;
import com.google.android.gms.cast.zzar;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import mo6arccs.MY3jR;
import mo6arccs.N1vNRFSd;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzy extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzy> CREATOR = new N1vNRFSd();
    public zzar fdmP9GD;
    public int gmzPK;
    public double njNibPNp;
    public boolean vo5p9AUA;
    public double vskcqLTQ;
    public int xINpNt2d;
    public ApplicationMetadata zYD7SXW6;

    public zzy(double d10, boolean z10, int i10, ApplicationMetadata applicationMetadata, int i11, zzar zzarVar, double d11) {
        this.njNibPNp = d10;
        this.vo5p9AUA = z10;
        this.gmzPK = i10;
        this.zYD7SXW6 = applicationMetadata;
        this.xINpNt2d = i11;
        this.fdmP9GD = zzarVar;
        this.vskcqLTQ = d11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzy)) {
            return false;
        }
        zzy zzyVar = (zzy) obj;
        if (this.njNibPNp == zzyVar.njNibPNp && this.vo5p9AUA == zzyVar.vo5p9AUA && this.gmzPK == zzyVar.gmzPK && MY3jR.osx7Pl0E(this.zYD7SXW6, zzyVar.zYD7SXW6) && this.xINpNt2d == zzyVar.xINpNt2d) {
            zzar zzarVar = this.fdmP9GD;
            if (MY3jR.osx7Pl0E(zzarVar, zzarVar) && this.vskcqLTQ == zzyVar.vskcqLTQ) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(Double.valueOf(this.njNibPNp), Boolean.valueOf(this.vo5p9AUA), Integer.valueOf(this.gmzPK), this.zYD7SXW6, Integer.valueOf(this.xINpNt2d), this.fdmP9GD, Double.valueOf(this.vskcqLTQ));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.rjljd6i(parcel, 2, this.njNibPNp);
        AAnYcst.eLbhX59K(parcel, 3, this.vo5p9AUA);
        AAnYcst.yxejkub(parcel, 4, this.gmzPK);
        AAnYcst.c1pvtY(parcel, 5, this.zYD7SXW6, i10, false);
        AAnYcst.yxejkub(parcel, 6, this.xINpNt2d);
        AAnYcst.c1pvtY(parcel, 7, this.fdmP9GD, i10, false);
        AAnYcst.rjljd6i(parcel, 8, this.vskcqLTQ);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
