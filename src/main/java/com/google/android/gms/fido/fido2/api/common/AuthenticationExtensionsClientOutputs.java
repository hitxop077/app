package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import yyn8q.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AuthenticationExtensionsClientOutputs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthenticationExtensionsClientOutputs> CREATOR = new Jg4Z0Io9();
    public final AuthenticationExtensionsCredPropsOutputs gmzPK;
    public final UvmEntries njNibPNp;
    public final zzf vo5p9AUA;
    public final zzh zYD7SXW6;

    public AuthenticationExtensionsClientOutputs(UvmEntries uvmEntries, zzf zzfVar, AuthenticationExtensionsCredPropsOutputs authenticationExtensionsCredPropsOutputs, zzh zzhVar) {
        this.njNibPNp = uvmEntries;
        this.vo5p9AUA = zzfVar;
        this.gmzPK = authenticationExtensionsCredPropsOutputs;
        this.zYD7SXW6 = zzhVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensionsClientOutputs)) {
            return false;
        }
        AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = (AuthenticationExtensionsClientOutputs) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, authenticationExtensionsClientOutputs.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, authenticationExtensionsClientOutputs.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, authenticationExtensionsClientOutputs.gmzPK) && Lx1jI.eszJ2B0a(this.zYD7SXW6, authenticationExtensionsClientOutputs.zYD7SXW6);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
    }

    public UvmEntries q1ORKN() {
        return this.njNibPNp;
    }

    public AuthenticationExtensionsCredPropsOutputs qLLw0g() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, q1ORKN(), i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, qLLw0g(), i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 4, this.zYD7SXW6, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
