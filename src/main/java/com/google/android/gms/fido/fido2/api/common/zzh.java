package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.Arrays;
import yyn8q.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR = new RkdvoZ();
    public final boolean njNibPNp;
    public final byte[] vo5p9AUA;

    public zzh(boolean z10, byte[] bArr) {
        this.njNibPNp = z10;
        this.vo5p9AUA = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzh)) {
            return false;
        }
        zzh zzhVar = (zzh) obj;
        return this.njNibPNp == zzhVar.njNibPNp && Arrays.equals(this.vo5p9AUA, zzhVar.vo5p9AUA);
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(Boolean.valueOf(this.njNibPNp), this.vo5p9AUA);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.eLbhX59K(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.dUI84(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
