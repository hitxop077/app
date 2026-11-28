package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = new yyn8q.GU39Hcg();
    public final byte[][] njNibPNp;

    public zzai(byte[][] bArr) {
        VVpVRy.eszJ2B0a(bArr != null);
        VVpVRy.eszJ2B0a(1 == ((bArr.length & 1) ^ 1));
        int i10 = 0;
        while (i10 < bArr.length) {
            VVpVRy.eszJ2B0a(i10 == 0 || bArr[i10] != null);
            int i11 = i10 + 1;
            VVpVRy.eszJ2B0a(bArr[i11] != null);
            int length = bArr[i11].length;
            VVpVRy.eszJ2B0a(length == 32 || length == 64);
            i10 += 2;
        }
        this.njNibPNp = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzai) {
            return Arrays.deepEquals(this.njNibPNp, ((zzai) obj).njNibPNp);
        }
        return false;
    }

    public final int hashCode() {
        int iAXYSYCVY = 0;
        for (byte[] bArr : this.njNibPNp) {
            iAXYSYCVY ^= Lx1jI.aXYSYCVY(bArr);
        }
        return iAXYSYCVY;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.oZ7qYn(parcel, 1, this.njNibPNp, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
