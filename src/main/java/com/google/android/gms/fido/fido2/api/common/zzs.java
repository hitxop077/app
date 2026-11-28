package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.util.HashSet;
import java.util.List;
import yyn8q.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new Qq2TyU2J();
    public final List njNibPNp;

    public zzs(List list) {
        this.njNibPNp = (List) VVpVRy.uTIfLNK0(list);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzs)) {
            return false;
        }
        zzs zzsVar = (zzs) obj;
        return this.njNibPNp.containsAll(zzsVar.njNibPNp) && zzsVar.njNibPNp.containsAll(this.njNibPNp);
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(new HashSet(this.njNibPNp));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.jdF33N(parcel, 1, this.njNibPNp, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
