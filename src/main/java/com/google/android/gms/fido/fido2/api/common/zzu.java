package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import yyn8q.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzu> CREATOR = new AfGFIA();
    public final boolean njNibPNp;

    public zzu(boolean z10) {
        this.njNibPNp = ((Boolean) VVpVRy.uTIfLNK0(Boolean.valueOf(z10))).booleanValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzu) && this.njNibPNp == ((zzu) obj).njNibPNp;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(Boolean.valueOf(this.njNibPNp));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.eLbhX59K(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
