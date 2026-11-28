package com.google.android.gms.fido.fido2.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import yyn8q.GMtmhHQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class BrowserPublicKeyCredentialCreationOptions extends BrowserRequestOptions {
    public static final Parcelable.Creator<BrowserPublicKeyCredentialCreationOptions> CREATOR = new GMtmhHQ();
    public final byte[] gmzPK;
    public final PublicKeyCredentialCreationOptions njNibPNp;
    public final Uri vo5p9AUA;

    public BrowserPublicKeyCredentialCreationOptions(PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions, Uri uri, byte[] bArr) {
        this.njNibPNp = (PublicKeyCredentialCreationOptions) VVpVRy.uTIfLNK0(publicKeyCredentialCreationOptions);
        egsKh(uri);
        this.vo5p9AUA = uri;
        fIz14cTt(bArr);
        this.gmzPK = bArr;
    }

    public static Uri egsKh(Uri uri) {
        VVpVRy.uTIfLNK0(uri);
        VVpVRy.aXYSYCVY(uri.getScheme() != null, "origin scheme must be non-empty");
        VVpVRy.aXYSYCVY(uri.getAuthority() != null, "origin authority must be non-empty");
        return uri;
    }

    public static byte[] fIz14cTt(byte[] bArr) {
        boolean z10 = true;
        if (bArr != null && bArr.length != 32) {
            z10 = false;
        }
        VVpVRy.aXYSYCVY(z10, "clientDataHash must be 32 bytes long");
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BrowserPublicKeyCredentialCreationOptions)) {
            return false;
        }
        BrowserPublicKeyCredentialCreationOptions browserPublicKeyCredentialCreationOptions = (BrowserPublicKeyCredentialCreationOptions) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, browserPublicKeyCredentialCreationOptions.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, browserPublicKeyCredentialCreationOptions.vo5p9AUA);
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

    public PublicKeyCredentialCreationOptions yxejkub() {
        return this.njNibPNp;
    }
}
