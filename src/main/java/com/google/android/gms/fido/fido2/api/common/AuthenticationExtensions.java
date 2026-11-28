package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import yyn8q.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AuthenticationExtensions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthenticationExtensions> CREATOR = new XR9Xco();
    public final GoogleThirdPartyPaymentExtension dNE3s;
    public final zzad fdmP9GD;
    public final UserVerificationMethodExtension gmzPK;
    public final zzai i2VlO;
    public final FidoAppIdExtension njNibPNp;
    public final zzag pz7TsV;
    public final zzs vo5p9AUA;
    public final zzu vskcqLTQ;
    public final zzab xINpNt2d;
    public final zzz zYD7SXW6;

    public AuthenticationExtensions(FidoAppIdExtension fidoAppIdExtension, zzs zzsVar, UserVerificationMethodExtension userVerificationMethodExtension, zzz zzzVar, zzab zzabVar, zzad zzadVar, zzu zzuVar, zzag zzagVar, GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension, zzai zzaiVar) {
        this.njNibPNp = fidoAppIdExtension;
        this.gmzPK = userVerificationMethodExtension;
        this.vo5p9AUA = zzsVar;
        this.zYD7SXW6 = zzzVar;
        this.xINpNt2d = zzabVar;
        this.fdmP9GD = zzadVar;
        this.vskcqLTQ = zzuVar;
        this.pz7TsV = zzagVar;
        this.dNE3s = googleThirdPartyPaymentExtension;
        this.i2VlO = zzaiVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensions)) {
            return false;
        }
        AuthenticationExtensions authenticationExtensions = (AuthenticationExtensions) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, authenticationExtensions.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, authenticationExtensions.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, authenticationExtensions.gmzPK) && Lx1jI.eszJ2B0a(this.zYD7SXW6, authenticationExtensions.zYD7SXW6) && Lx1jI.eszJ2B0a(this.xINpNt2d, authenticationExtensions.xINpNt2d) && Lx1jI.eszJ2B0a(this.fdmP9GD, authenticationExtensions.fdmP9GD) && Lx1jI.eszJ2B0a(this.vskcqLTQ, authenticationExtensions.vskcqLTQ) && Lx1jI.eszJ2B0a(this.pz7TsV, authenticationExtensions.pz7TsV) && Lx1jI.eszJ2B0a(this.dNE3s, authenticationExtensions.dNE3s) && Lx1jI.eszJ2B0a(this.i2VlO, authenticationExtensions.i2VlO);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s, this.i2VlO);
    }

    public UserVerificationMethodExtension q1ORKN() {
        return this.gmzPK;
    }

    public FidoAppIdExtension qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, qLLw0g(), i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, this.vo5p9AUA, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 4, q1ORKN(), i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 5, this.zYD7SXW6, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 6, this.xINpNt2d, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 7, this.fdmP9GD, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 8, this.vskcqLTQ, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 9, this.pz7TsV, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 10, this.dNE3s, i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 11, this.i2VlO, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
