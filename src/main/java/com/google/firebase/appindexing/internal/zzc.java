package com.google.firebase.appindexing.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.icing.XR9Xco;
import p399n.MY3jR;
import p459p.XbU7b;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzc extends AbstractSafeParcelable implements MY3jR {
    public static final Parcelable.Creator<zzc> CREATOR = new XbU7b();
    public final String fdmP9GD;
    public final String gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;
    public final Bundle vskcqLTQ;
    public final zzb xINpNt2d;
    public final String zYD7SXW6;

    public zzc(String str, String str2, String str3, String str4, zzb zzbVar, String str5, Bundle bundle) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
        this.zYD7SXW6 = str4;
        this.xINpNt2d = zzbVar;
        this.fdmP9GD = str5;
        if (bundle != null) {
            this.vskcqLTQ = bundle;
        } else {
            this.vskcqLTQ = Bundle.EMPTY;
        }
        ClassLoader classLoader = zzc.class.getClassLoader();
        XR9Xco.eszJ2B0a(classLoader);
        this.vskcqLTQ.setClassLoader(classLoader);
    }

    public final zzb qLLw0g() {
        return this.xINpNt2d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ActionImpl { { actionType: '");
        sb2.append(this.njNibPNp);
        sb2.append("' } { objectName: '");
        sb2.append(this.vo5p9AUA);
        sb2.append("' } { objectUrl: '");
        sb2.append(this.gmzPK);
        sb2.append("' } ");
        if (this.zYD7SXW6 != null) {
            sb2.append("{ objectSameAs: '");
            sb2.append(this.zYD7SXW6);
            sb2.append("' } ");
        }
        if (this.xINpNt2d != null) {
            sb2.append("{ metadata: '");
            sb2.append(this.xINpNt2d.toString());
            sb2.append("' } ");
        }
        if (this.fdmP9GD != null) {
            sb2.append("{ actionStatus: '");
            sb2.append(this.fdmP9GD);
            sb2.append("' } ");
        }
        if (!this.vskcqLTQ.isEmpty()) {
            sb2.append("{ ");
            sb2.append(this.vskcqLTQ);
            sb2.append(" } ");
        }
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, this.njNibPNp, false);
        AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        AAnYcst.mK94T(parcel, 4, this.zYD7SXW6, false);
        AAnYcst.c1pvtY(parcel, 5, this.xINpNt2d, i10, false);
        AAnYcst.mK94T(parcel, 6, this.fdmP9GD, false);
        AAnYcst.ivfTYNl(parcel, 7, this.vskcqLTQ, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
