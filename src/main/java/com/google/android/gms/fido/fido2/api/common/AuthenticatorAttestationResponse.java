package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.AliKj1I;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.util.Arrays;
import yyn8q.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AuthenticatorAttestationResponse extends AuthenticatorResponse {
    public static final Parcelable.Creator<AuthenticatorAttestationResponse> CREATOR = new PGzD6265();
    public final byte[] gmzPK;
    public final byte[] njNibPNp;
    public final byte[] vo5p9AUA;
    public final String[] zYD7SXW6;

    public AuthenticatorAttestationResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        this.njNibPNp = (byte[]) VVpVRy.uTIfLNK0(bArr);
        this.vo5p9AUA = (byte[]) VVpVRy.uTIfLNK0(bArr2);
        this.gmzPK = (byte[]) VVpVRy.uTIfLNK0(bArr3);
        this.zYD7SXW6 = (String[]) VVpVRy.uTIfLNK0(strArr);
    }

    public String[] egsKh() {
        return this.zYD7SXW6;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorAttestationResponse)) {
            return false;
        }
        AuthenticatorAttestationResponse authenticatorAttestationResponse = (AuthenticatorAttestationResponse) obj;
        return Arrays.equals(this.njNibPNp, authenticatorAttestationResponse.njNibPNp) && Arrays.equals(this.vo5p9AUA, authenticatorAttestationResponse.vo5p9AUA) && Arrays.equals(this.gmzPK, authenticatorAttestationResponse.gmzPK);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(Arrays.hashCode(this.njNibPNp)), Integer.valueOf(Arrays.hashCode(this.vo5p9AUA)), Integer.valueOf(Arrays.hashCode(this.gmzPK)));
    }

    public byte[] q1ORKN() {
        return this.vo5p9AUA;
    }

    public byte[] qLLw0g() {
        return this.gmzPK;
    }

    public String toString() {
        com.google.android.gms.internal.fido.W7Cnq5 w7Cnq5EszJ2B0a = com.google.android.gms.internal.fido.GU39Hcg.eszJ2B0a(this);
        AliKj1I aliKj1IELbhX59K = AliKj1I.eLbhX59K();
        byte[] bArr = this.njNibPNp;
        w7Cnq5EszJ2B0a.aXYSYCVY("keyHandle", aliKj1IELbhX59K.zDWsfFRp(bArr, 0, bArr.length));
        AliKj1I aliKj1IELbhX59K2 = AliKj1I.eLbhX59K();
        byte[] bArr2 = this.vo5p9AUA;
        w7Cnq5EszJ2B0a.aXYSYCVY("clientDataJSON", aliKj1IELbhX59K2.zDWsfFRp(bArr2, 0, bArr2.length));
        AliKj1I aliKj1IELbhX59K3 = AliKj1I.eLbhX59K();
        byte[] bArr3 = this.gmzPK;
        w7Cnq5EszJ2B0a.aXYSYCVY("attestationObject", aliKj1IELbhX59K3.zDWsfFRp(bArr3, 0, bArr3.length));
        w7Cnq5EszJ2B0a.aXYSYCVY("transports", Arrays.toString(this.zYD7SXW6));
        return w7Cnq5EszJ2B0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.dUI84(parcel, 2, yxejkub(), false);
        yp21t1.AAnYcst.dUI84(parcel, 3, q1ORKN(), false);
        yp21t1.AAnYcst.dUI84(parcel, 4, qLLw0g(), false);
        yp21t1.AAnYcst.eTQUrp(parcel, 5, egsKh(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public byte[] yxejkub() {
        return this.njNibPNp;
    }
}
