package com.google.android.gms.location.places;

import an89d.W7Cnq5;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import java.util.Set;
import p3rp13dp.HicDZW;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR;
    public static final Set fdmP9GD;
    public static final zzp gmzPK;
    public static final zzp xINpNt2d;
    public static final zzp zYD7SXW6;
    public final String njNibPNp;
    public final int vo5p9AUA;

    static {
        zzp zzpVarQLLw0g = qLLw0g("test_type", 1);
        gmzPK = zzpVarQLLw0g;
        zzp zzpVarQLLw0g2 = qLLw0g("labeled_place", 6);
        zYD7SXW6 = zzpVarQLLw0g2;
        zzp zzpVarQLLw0g3 = qLLw0g("here_content", 7);
        xINpNt2d = zzpVarQLLw0g3;
        fdmP9GD = W7Cnq5.zDWsfFRp(zzpVarQLLw0g, zzpVarQLLw0g2, zzpVarQLLw0g3);
        CREATOR = new HicDZW();
    }

    public zzp(String str, int i10) {
        VVpVRy.dUI84(str);
        this.njNibPNp = str;
        this.vo5p9AUA = i10;
    }

    public static zzp qLLw0g(String str, int i10) {
        return new zzp(str, i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzp)) {
            return false;
        }
        zzp zzpVar = (zzp) obj;
        return this.njNibPNp.equals(zzpVar.njNibPNp) && this.vo5p9AUA == zzpVar.vo5p9AUA;
    }

    public final int hashCode() {
        return this.njNibPNp.hashCode();
    }

    public final String toString() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, this.njNibPNp, false);
        AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
