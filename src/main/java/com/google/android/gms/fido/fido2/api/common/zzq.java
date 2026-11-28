package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.util.Arrays;
import yyn8q.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new EY5bX();
    public final byte[] gmzPK;
    public final long njNibPNp;
    public final byte[] vo5p9AUA;
    public final byte[] zYD7SXW6;

    public zzq(long j10, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.njNibPNp = j10;
        this.vo5p9AUA = (byte[]) VVpVRy.uTIfLNK0(bArr);
        this.gmzPK = (byte[]) VVpVRy.uTIfLNK0(bArr2);
        this.zYD7SXW6 = (byte[]) VVpVRy.uTIfLNK0(bArr3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        return this.njNibPNp == zzqVar.njNibPNp && Arrays.equals(this.vo5p9AUA, zzqVar.vo5p9AUA) && Arrays.equals(this.gmzPK, zzqVar.gmzPK) && Arrays.equals(this.zYD7SXW6, zzqVar.zYD7SXW6);
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(Long.valueOf(this.njNibPNp), this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.dUI84(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.dUI84(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.dUI84(parcel, 4, this.zYD7SXW6, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
