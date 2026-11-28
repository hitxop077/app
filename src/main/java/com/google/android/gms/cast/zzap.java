package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import pdtz1zs.NUIvmoc;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzap> CREATOR = new NUIvmoc();
    public final float gmzPK;
    public final float njNibPNp;
    public final float vo5p9AUA;

    public zzap(float f10, float f11, float f12) {
        this.njNibPNp = f10;
        this.vo5p9AUA = f11;
        this.gmzPK = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzap)) {
            return false;
        }
        zzap zzapVar = (zzap) obj;
        return this.njNibPNp == zzapVar.njNibPNp && this.vo5p9AUA == zzapVar.vo5p9AUA && this.gmzPK == zzapVar.gmzPK;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(Float.valueOf(this.njNibPNp), Float.valueOf(this.vo5p9AUA), Float.valueOf(this.gmzPK));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.qLLw0g(parcel, 2, this.njNibPNp);
        AAnYcst.qLLw0g(parcel, 3, this.vo5p9AUA);
        AAnYcst.qLLw0g(parcel, 4, this.gmzPK);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
