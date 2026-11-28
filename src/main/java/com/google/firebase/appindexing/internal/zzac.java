package com.google.firebase.appindexing.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.icing.XR9Xco;
import f5zilcb.Lx1jI;
import p459p.LksRT6;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzac> CREATOR = new LksRT6();
    public final String gmzPK;
    public final boolean njNibPNp;
    public final int vo5p9AUA;
    public final Bundle xINpNt2d;
    public final Bundle zYD7SXW6;

    public zzac(boolean z10, int i10, String str, Bundle bundle, Bundle bundle2) {
        this.njNibPNp = z10;
        this.vo5p9AUA = i10;
        this.gmzPK = str;
        this.zYD7SXW6 = bundle == null ? new Bundle() : bundle;
        bundle2 = bundle2 == null ? new Bundle() : bundle2;
        this.xINpNt2d = bundle2;
        ClassLoader classLoader = zzac.class.getClassLoader();
        XR9Xco.eszJ2B0a(classLoader);
        bundle2.setClassLoader(classLoader);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzac)) {
            return false;
        }
        zzac zzacVar = (zzac) obj;
        return Lx1jI.eszJ2B0a(Boolean.valueOf(this.njNibPNp), Boolean.valueOf(zzacVar.njNibPNp)) && Lx1jI.eszJ2B0a(Integer.valueOf(this.vo5p9AUA), Integer.valueOf(zzacVar.vo5p9AUA)) && Lx1jI.eszJ2B0a(this.gmzPK, zzacVar.gmzPK) && Thing.fIz14cTt(this.zYD7SXW6, zzacVar.zYD7SXW6) && Thing.fIz14cTt(this.xINpNt2d, zzacVar.xINpNt2d);
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(Boolean.valueOf(this.njNibPNp), Integer.valueOf(this.vo5p9AUA), this.gmzPK, Integer.valueOf(Thing.zlPyDfl(this.zYD7SXW6)), Integer.valueOf(Thing.zlPyDfl(this.xINpNt2d)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("worksOffline: ");
        sb2.append(this.njNibPNp);
        sb2.append(", score: ");
        sb2.append(this.vo5p9AUA);
        if (!this.gmzPK.isEmpty()) {
            sb2.append(", accountEmail: ");
            sb2.append(this.gmzPK);
        }
        Bundle bundle = this.zYD7SXW6;
        if (bundle != null && !bundle.isEmpty()) {
            sb2.append(", Properties { ");
            Thing.egsKh(this.zYD7SXW6, sb2);
            sb2.append("}");
        }
        if (!this.xINpNt2d.isEmpty()) {
            sb2.append(", embeddingProperties { ");
            Thing.egsKh(this.xINpNt2d, sb2);
            sb2.append("}");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.eLbhX59K(parcel, 1, this.njNibPNp);
        AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        AAnYcst.ivfTYNl(parcel, 4, this.zYD7SXW6, false);
        AAnYcst.ivfTYNl(parcel, 5, this.xINpNt2d, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
