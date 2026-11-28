package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.util.Arrays;
import yyn8q.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PublicKeyCredentialUserEntity extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredentialUserEntity> CREATOR = new U080F();
    public final String gmzPK;
    public final byte[] njNibPNp;
    public final String vo5p9AUA;
    public final String zYD7SXW6;

    public PublicKeyCredentialUserEntity(byte[] bArr, String str, String str2, String str3) {
        this.njNibPNp = (byte[]) VVpVRy.uTIfLNK0(bArr);
        this.vo5p9AUA = (String) VVpVRy.uTIfLNK0(str);
        this.gmzPK = str2;
        this.zYD7SXW6 = (String) VVpVRy.uTIfLNK0(str3);
    }

    public String egsKh() {
        return this.vo5p9AUA;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialUserEntity)) {
            return false;
        }
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) obj;
        return Arrays.equals(this.njNibPNp, publicKeyCredentialUserEntity.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, publicKeyCredentialUserEntity.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, publicKeyCredentialUserEntity.gmzPK) && Lx1jI.eszJ2B0a(this.zYD7SXW6, publicKeyCredentialUserEntity.zYD7SXW6);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
    }

    public String q1ORKN() {
        return this.gmzPK;
    }

    public String qLLw0g() {
        return this.zYD7SXW6;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.dUI84(parcel, 2, yxejkub(), false);
        yp21t1.AAnYcst.mK94T(parcel, 3, egsKh(), false);
        yp21t1.AAnYcst.mK94T(parcel, 4, q1ORKN(), false);
        yp21t1.AAnYcst.mK94T(parcel, 5, qLLw0g(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public byte[] yxejkub() {
        return this.njNibPNp;
    }
}
