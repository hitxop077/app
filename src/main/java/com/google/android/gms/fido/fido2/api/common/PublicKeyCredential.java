package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.util.Arrays;
import yyn8q.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PublicKeyCredential extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredential> CREATOR = new JQAVH();
    public final AuthenticatorErrorResponse fdmP9GD;
    public final byte[] gmzPK;
    public final String njNibPNp;
    public final String pz7TsV;
    public final String vo5p9AUA;
    public final AuthenticationExtensionsClientOutputs vskcqLTQ;
    public final AuthenticatorAssertionResponse xINpNt2d;
    public final AuthenticatorAttestationResponse zYD7SXW6;

    public PublicKeyCredential(String str, String str2, byte[] bArr, AuthenticatorAttestationResponse authenticatorAttestationResponse, AuthenticatorAssertionResponse authenticatorAssertionResponse, AuthenticatorErrorResponse authenticatorErrorResponse, AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs, String str3) {
        boolean z10 = true;
        if ((authenticatorAttestationResponse == null || authenticatorAssertionResponse != null || authenticatorErrorResponse != null) && ((authenticatorAttestationResponse != null || authenticatorAssertionResponse == null || authenticatorErrorResponse != null) && (authenticatorAttestationResponse != null || authenticatorAssertionResponse != null || authenticatorErrorResponse == null))) {
            z10 = false;
        }
        VVpVRy.eszJ2B0a(z10);
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = bArr;
        this.zYD7SXW6 = authenticatorAttestationResponse;
        this.xINpNt2d = authenticatorAssertionResponse;
        this.fdmP9GD = authenticatorErrorResponse;
        this.vskcqLTQ = authenticationExtensionsClientOutputs;
        this.pz7TsV = str3;
    }

    public byte[] egsKh() {
        return this.gmzPK;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredential)) {
            return false;
        }
        PublicKeyCredential publicKeyCredential = (PublicKeyCredential) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, publicKeyCredential.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, publicKeyCredential.vo5p9AUA) && Arrays.equals(this.gmzPK, publicKeyCredential.gmzPK) && Lx1jI.eszJ2B0a(this.zYD7SXW6, publicKeyCredential.zYD7SXW6) && Lx1jI.eszJ2B0a(this.xINpNt2d, publicKeyCredential.xINpNt2d) && Lx1jI.eszJ2B0a(this.fdmP9GD, publicKeyCredential.fdmP9GD) && Lx1jI.eszJ2B0a(this.vskcqLTQ, publicKeyCredential.vskcqLTQ) && Lx1jI.eszJ2B0a(this.pz7TsV, publicKeyCredential.pz7TsV);
    }

    public String fIz14cTt() {
        return this.vo5p9AUA;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.xINpNt2d, this.zYD7SXW6, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV);
    }

    public AuthenticationExtensionsClientOutputs q1ORKN() {
        return this.vskcqLTQ;
    }

    public String qLLw0g() {
        return this.pz7TsV;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, yxejkub(), false);
        yp21t1.AAnYcst.mK94T(parcel, 2, fIz14cTt(), false);
        yp21t1.AAnYcst.dUI84(parcel, 3, egsKh(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 4, this.zYD7SXW6, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 5, this.xINpNt2d, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 6, this.fdmP9GD, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 7, q1ORKN(), i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 8, qLLw0g(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.njNibPNp;
    }
}
