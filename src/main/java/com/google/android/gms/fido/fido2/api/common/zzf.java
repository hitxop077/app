package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.Arrays;
import yyn8q.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new LksRT6();
    public final byte[] njNibPNp;
    public final byte[] vo5p9AUA;

    public zzf(byte[] bArr, byte[] bArr2) {
        this.njNibPNp = bArr;
        this.vo5p9AUA = bArr2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzf)) {
            return false;
        }
        zzf zzfVar = (zzf) obj;
        return Arrays.equals(this.njNibPNp, zzfVar.njNibPNp) && Arrays.equals(this.vo5p9AUA, zzfVar.vo5p9AUA);
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.dUI84(parcel, 1, this.njNibPNp, false);
        yp21t1.AAnYcst.dUI84(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
