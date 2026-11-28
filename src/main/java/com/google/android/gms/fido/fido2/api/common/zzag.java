package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzag extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzag> CREATOR = new yyn8q.W7Cnq5();
    public final String njNibPNp;

    public zzag(String str) {
        this.njNibPNp = (String) VVpVRy.uTIfLNK0(str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzag) {
            return this.njNibPNp.equals(((zzag) obj).njNibPNp);
        }
        return false;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, this.njNibPNp, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
