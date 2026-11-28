package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.util.Arrays;
import java.util.List;
import yyn8q.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PublicKeyCredentialCreationOptions extends RequestOptions {
    public static final Parcelable.Creator<PublicKeyCredentialCreationOptions> CREATOR = new HicDZW();
    public final TokenBinding dNE3s;
    public final List fdmP9GD;
    public final byte[] gmzPK;
    public final AttestationConveyancePreference i2VlO;
    public final PublicKeyCredentialRpEntity njNibPNp;
    public final Integer pz7TsV;
    public final PublicKeyCredentialUserEntity vo5p9AUA;
    public final AuthenticatorSelectionCriteria vskcqLTQ;
    public final Double xINpNt2d;
    public final List zYD7SXW6;
    public final AuthenticationExtensions zigsCJW;

    public PublicKeyCredentialCreationOptions(PublicKeyCredentialRpEntity publicKeyCredentialRpEntity, PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, byte[] bArr, List list, Double d10, List list2, AuthenticatorSelectionCriteria authenticatorSelectionCriteria, Integer num, TokenBinding tokenBinding, String str, AuthenticationExtensions authenticationExtensions) {
        this.njNibPNp = (PublicKeyCredentialRpEntity) VVpVRy.uTIfLNK0(publicKeyCredentialRpEntity);
        this.vo5p9AUA = (PublicKeyCredentialUserEntity) VVpVRy.uTIfLNK0(publicKeyCredentialUserEntity);
        this.gmzPK = (byte[]) VVpVRy.uTIfLNK0(bArr);
        this.zYD7SXW6 = (List) VVpVRy.uTIfLNK0(list);
        this.xINpNt2d = d10;
        this.fdmP9GD = list2;
        this.vskcqLTQ = authenticatorSelectionCriteria;
        this.pz7TsV = num;
        this.dNE3s = tokenBinding;
        if (str != null) {
            try {
                this.i2VlO = AttestationConveyancePreference.fromString(str);
            } catch (AttestationConveyancePreference.MY3jR e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            this.i2VlO = null;
        }
        this.zigsCJW = authenticationExtensions;
    }

    public Integer aB0u11() {
        return this.pz7TsV;
    }

    public byte[] egsKh() {
        return this.gmzPK;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (!(obj instanceof PublicKeyCredentialCreationOptions)) {
            return false;
        }
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, publicKeyCredentialCreationOptions.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, publicKeyCredentialCreationOptions.vo5p9AUA) && Arrays.equals(this.gmzPK, publicKeyCredentialCreationOptions.gmzPK) && Lx1jI.eszJ2B0a(this.xINpNt2d, publicKeyCredentialCreationOptions.xINpNt2d) && this.zYD7SXW6.containsAll(publicKeyCredentialCreationOptions.zYD7SXW6) && publicKeyCredentialCreationOptions.zYD7SXW6.containsAll(this.zYD7SXW6) && (((list = this.fdmP9GD) == null && publicKeyCredentialCreationOptions.fdmP9GD == null) || (list != null && (list2 = publicKeyCredentialCreationOptions.fdmP9GD) != null && list.containsAll(list2) && publicKeyCredentialCreationOptions.fdmP9GD.containsAll(this.fdmP9GD))) && Lx1jI.eszJ2B0a(this.vskcqLTQ, publicKeyCredentialCreationOptions.vskcqLTQ) && Lx1jI.eszJ2B0a(this.pz7TsV, publicKeyCredentialCreationOptions.pz7TsV) && Lx1jI.eszJ2B0a(this.dNE3s, publicKeyCredentialCreationOptions.dNE3s) && Lx1jI.eszJ2B0a(this.i2VlO, publicKeyCredentialCreationOptions.i2VlO) && Lx1jI.eszJ2B0a(this.zigsCJW, publicKeyCredentialCreationOptions.zigsCJW);
    }

    public List fIz14cTt() {
        return this.fdmP9GD;
    }

    public TokenBinding hLnhOuCL() {
        return this.dNE3s;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, Integer.valueOf(Arrays.hashCode(this.gmzPK)), this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s, this.i2VlO, this.zigsCJW);
    }

    public PublicKeyCredentialUserEntity kD6QDVn() {
        return this.vo5p9AUA;
    }

    public Double mtvoSHYx() {
        return this.xINpNt2d;
    }

    public AuthenticationExtensions q1ORKN() {
        return this.zigsCJW;
    }

    public String qLLw0g() {
        AttestationConveyancePreference attestationConveyancePreference = this.i2VlO;
        if (attestationConveyancePreference == null) {
            return null;
        }
        return attestationConveyancePreference.toString();
    }

    public PublicKeyCredentialRpEntity vY04b() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, vY04b(), i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, kD6QDVn(), i10, false);
        yp21t1.AAnYcst.dUI84(parcel, 4, egsKh(), false);
        yp21t1.AAnYcst.jdF33N(parcel, 5, zlPyDfl(), false);
        yp21t1.AAnYcst.zPJpxWz(parcel, 6, mtvoSHYx(), false);
        yp21t1.AAnYcst.jdF33N(parcel, 7, fIz14cTt(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 8, yxejkub(), i10, false);
        yp21t1.AAnYcst.jAM6dcNA(parcel, 9, aB0u11(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 10, hLnhOuCL(), i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 11, qLLw0g(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 12, q1ORKN(), i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public AuthenticatorSelectionCriteria yxejkub() {
        return this.vskcqLTQ;
    }

    public List zlPyDfl() {
        return this.zYD7SXW6;
    }
}
