package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import yyn8q.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PublicKeyCredentialParameters extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredentialParameters> CREATOR = new Bv3FS();
    public final PublicKeyCredentialType njNibPNp;
    public final COSEAlgorithmIdentifier vo5p9AUA;

    public PublicKeyCredentialParameters(String str, int i10) {
        VVpVRy.uTIfLNK0(str);
        try {
            this.njNibPNp = PublicKeyCredentialType.fromString(str);
            VVpVRy.uTIfLNK0(Integer.valueOf(i10));
            try {
                this.vo5p9AUA = COSEAlgorithmIdentifier.eszJ2B0a(i10);
            } catch (COSEAlgorithmIdentifier.MY3jR e10) {
                throw new IllegalArgumentException(e10);
            }
        } catch (PublicKeyCredentialType.MY3jR e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialParameters)) {
            return false;
        }
        PublicKeyCredentialParameters publicKeyCredentialParameters = (PublicKeyCredentialParameters) obj;
        return this.njNibPNp.equals(publicKeyCredentialParameters.njNibPNp) && this.vo5p9AUA.equals(publicKeyCredentialParameters.vo5p9AUA);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA);
    }

    public String q1ORKN() {
        return this.njNibPNp.toString();
    }

    public int qLLw0g() {
        return this.vo5p9AUA.aXYSYCVY();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 2, q1ORKN(), false);
        yp21t1.AAnYcst.jAM6dcNA(parcel, 3, Integer.valueOf(qLLw0g()), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
