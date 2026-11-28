package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import f5zilcb.Lx1jI;
import yyn8q.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AuthenticatorErrorResponse extends AuthenticatorResponse {
    public static final Parcelable.Creator<AuthenticatorErrorResponse> CREATOR = new AliKj1I();
    public final int gmzPK;
    public final ErrorCode njNibPNp;
    public final String vo5p9AUA;

    public AuthenticatorErrorResponse(int i10, String str, int i11) {
        try {
            this.njNibPNp = ErrorCode.toErrorCode(i10);
            this.vo5p9AUA = str;
            this.gmzPK = i11;
        } catch (ErrorCode.MY3jR e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorErrorResponse)) {
            return false;
        }
        AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, authenticatorErrorResponse.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, authenticatorErrorResponse.vo5p9AUA) && Lx1jI.eszJ2B0a(Integer.valueOf(this.gmzPK), Integer.valueOf(authenticatorErrorResponse.gmzPK));
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, Integer.valueOf(this.gmzPK));
    }

    public String q1ORKN() {
        return this.vo5p9AUA;
    }

    public int qLLw0g() {
        return this.njNibPNp.getCode();
    }

    public String toString() {
        com.google.android.gms.internal.fido.W7Cnq5 w7Cnq5EszJ2B0a = com.google.android.gms.internal.fido.GU39Hcg.eszJ2B0a(this);
        w7Cnq5EszJ2B0a.eszJ2B0a("errorCode", this.njNibPNp.getCode());
        String str = this.vo5p9AUA;
        if (str != null) {
            w7Cnq5EszJ2B0a.aXYSYCVY("errorMessage", str);
        }
        return w7Cnq5EszJ2B0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 2, qLLw0g());
        yp21t1.AAnYcst.mK94T(parcel, 3, q1ORKN(), false);
        yp21t1.AAnYcst.yxejkub(parcel, 4, this.gmzPK);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
