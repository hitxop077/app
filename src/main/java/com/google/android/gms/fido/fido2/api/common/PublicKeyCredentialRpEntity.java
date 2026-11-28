package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import yyn8q.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PublicKeyCredentialRpEntity extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredentialRpEntity> CREATOR = new SFMiYa();
    public final String gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;

    public PublicKeyCredentialRpEntity(String str, String str2, String str3) {
        this.njNibPNp = (String) VVpVRy.uTIfLNK0(str);
        this.vo5p9AUA = (String) VVpVRy.uTIfLNK0(str2);
        this.gmzPK = str3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialRpEntity)) {
            return false;
        }
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, publicKeyCredentialRpEntity.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, publicKeyCredentialRpEntity.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, publicKeyCredentialRpEntity.gmzPK);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
    }

    public String q1ORKN() {
        return this.njNibPNp;
    }

    public String qLLw0g() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 2, q1ORKN(), false);
        yp21t1.AAnYcst.mK94T(parcel, 3, yxejkub(), false);
        yp21t1.AAnYcst.mK94T(parcel, 4, qLLw0g(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.vo5p9AUA;
    }
}
