package com.google.android.gms.fido.fido2.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import yyn8q.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class BrowserPublicKeyCredentialRequestOptions extends BrowserRequestOptions {
    public static final Parcelable.Creator<BrowserPublicKeyCredentialRequestOptions> CREATOR = new ZKBAd();
    public final byte[] gmzPK;
    public final PublicKeyCredentialRequestOptions njNibPNp;
    public final Uri vo5p9AUA;

    public BrowserPublicKeyCredentialRequestOptions(PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions, Uri uri, byte[] bArr) {
        this.njNibPNp = (PublicKeyCredentialRequestOptions) VVpVRy.uTIfLNK0(publicKeyCredentialRequestOptions);
        egsKh(uri);
        this.vo5p9AUA = uri;
        fIz14cTt(bArr);
        this.gmzPK = bArr;
    }

    private static Uri egsKh(Uri uri) {
        VVpVRy.uTIfLNK0(uri);
        VVpVRy.aXYSYCVY(uri.getScheme() != null, "origin scheme must be non-empty");
        VVpVRy.aXYSYCVY(uri.getAuthority() != null, "origin authority must be non-empty");
        return uri;
    }

    private static byte[] fIz14cTt(byte[] bArr) {
        boolean z10 = true;
        if (bArr != null && bArr.length != 32) {
            z10 = false;
        }
        VVpVRy.aXYSYCVY(z10, "clientDataHash must be 32 bytes long");
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BrowserPublicKeyCredentialRequestOptions)) {
            return false;
        }
        BrowserPublicKeyCredentialRequestOptions browserPublicKeyCredentialRequestOptions = (BrowserPublicKeyCredentialRequestOptions) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, browserPublicKeyCredentialRequestOptions.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, browserPublicKeyCredentialRequestOptions.vo5p9AUA);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA);
    }

    public Uri q1ORKN() {
        return this.vo5p9AUA;
    }

    public byte[] qLLw0g() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, yxejkub(), i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, q1ORKN(), i10, false);
        yp21t1.AAnYcst.dUI84(parcel, 4, qLLw0g(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public PublicKeyCredentialRequestOptions yxejkub() {
        return this.njNibPNp;
    }
}
