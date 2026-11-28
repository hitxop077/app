package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import f5zilcb.Lx1jI;
import java.util.Arrays;
import java.util.List;
import yyn8q.O5Z56VT6;
import yyn8q.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PublicKeyCredentialRequestOptions extends RequestOptions {
    public static final Parcelable.Creator<PublicKeyCredentialRequestOptions> CREATOR = new VVpVRy();
    public final Long dNE3s;
    public final TokenBinding fdmP9GD;
    public final String gmzPK;
    public final byte[] njNibPNp;
    public final AuthenticationExtensions pz7TsV;
    public final Double vo5p9AUA;
    public final zzay vskcqLTQ;
    public final Integer xINpNt2d;
    public final List zYD7SXW6;

    public PublicKeyCredentialRequestOptions(byte[] bArr, Double d10, String str, List list, Integer num, TokenBinding tokenBinding, String str2, AuthenticationExtensions authenticationExtensions, Long l10) {
        this.njNibPNp = (byte[]) f5zilcb.VVpVRy.uTIfLNK0(bArr);
        this.vo5p9AUA = d10;
        this.gmzPK = (String) f5zilcb.VVpVRy.uTIfLNK0(str);
        this.zYD7SXW6 = list;
        this.xINpNt2d = num;
        this.fdmP9GD = tokenBinding;
        this.dNE3s = l10;
        if (str2 != null) {
            try {
                this.vskcqLTQ = zzay.zza(str2);
            } catch (O5Z56VT6 e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            this.vskcqLTQ = null;
        }
        this.pz7TsV = authenticationExtensions;
    }

    public TokenBinding aB0u11() {
        return this.fdmP9GD;
    }

    public Integer egsKh() {
        return this.xINpNt2d;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (!(obj instanceof PublicKeyCredentialRequestOptions)) {
            return false;
        }
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = (PublicKeyCredentialRequestOptions) obj;
        return Arrays.equals(this.njNibPNp, publicKeyCredentialRequestOptions.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, publicKeyCredentialRequestOptions.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, publicKeyCredentialRequestOptions.gmzPK) && (((list = this.zYD7SXW6) == null && publicKeyCredentialRequestOptions.zYD7SXW6 == null) || (list != null && (list2 = publicKeyCredentialRequestOptions.zYD7SXW6) != null && list.containsAll(list2) && publicKeyCredentialRequestOptions.zYD7SXW6.containsAll(this.zYD7SXW6))) && Lx1jI.eszJ2B0a(this.xINpNt2d, publicKeyCredentialRequestOptions.xINpNt2d) && Lx1jI.eszJ2B0a(this.fdmP9GD, publicKeyCredentialRequestOptions.fdmP9GD) && Lx1jI.eszJ2B0a(this.vskcqLTQ, publicKeyCredentialRequestOptions.vskcqLTQ) && Lx1jI.eszJ2B0a(this.pz7TsV, publicKeyCredentialRequestOptions.pz7TsV) && Lx1jI.eszJ2B0a(this.dNE3s, publicKeyCredentialRequestOptions.dNE3s);
    }

    public String fIz14cTt() {
        return this.gmzPK;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(Arrays.hashCode(this.njNibPNp)), this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s);
    }

    public AuthenticationExtensions q1ORKN() {
        return this.pz7TsV;
    }

    public List qLLw0g() {
        return this.zYD7SXW6;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.dUI84(parcel, 2, yxejkub(), false);
        yp21t1.AAnYcst.zPJpxWz(parcel, 3, zlPyDfl(), false);
        yp21t1.AAnYcst.mK94T(parcel, 4, fIz14cTt(), false);
        yp21t1.AAnYcst.jdF33N(parcel, 5, qLLw0g(), false);
        yp21t1.AAnYcst.jAM6dcNA(parcel, 6, egsKh(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 7, aB0u11(), i10, false);
        zzay zzayVar = this.vskcqLTQ;
        yp21t1.AAnYcst.mK94T(parcel, 8, zzayVar == null ? null : zzayVar.toString(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 9, q1ORKN(), i10, false);
        yp21t1.AAnYcst.bsO5Vo(parcel, 10, this.dNE3s, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public byte[] yxejkub() {
        return this.njNibPNp;
    }

    public Double zlPyDfl() {
        return this.vo5p9AUA;
    }
}
