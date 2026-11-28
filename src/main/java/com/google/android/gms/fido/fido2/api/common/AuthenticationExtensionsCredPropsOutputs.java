package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import yyn8q.H8UuVVi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AuthenticationExtensionsCredPropsOutputs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthenticationExtensionsCredPropsOutputs> CREATOR = new H8UuVVi();
    public final boolean njNibPNp;

    public AuthenticationExtensionsCredPropsOutputs(boolean z10) {
        this.njNibPNp = z10;
    }

    public boolean equals(Object obj) {
        return (obj instanceof AuthenticationExtensionsCredPropsOutputs) && this.njNibPNp == ((AuthenticationExtensionsCredPropsOutputs) obj).njNibPNp;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Boolean.valueOf(this.njNibPNp));
    }

    public boolean qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.eLbhX59K(parcel, 1, qLLw0g());
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
