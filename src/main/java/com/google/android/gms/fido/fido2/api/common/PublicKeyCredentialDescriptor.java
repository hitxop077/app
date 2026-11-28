package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.fido.AfGFIA;
import com.google.android.gms.internal.fido.NUIvmoc;
import f5zilcb.VVpVRy;
import java.util.Arrays;
import java.util.List;
import yyn8q.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PublicKeyCredentialDescriptor extends AbstractSafeParcelable {
    public final List gmzPK;
    public final PublicKeyCredentialType njNibPNp;
    public final byte[] vo5p9AUA;
    public static final NUIvmoc zYD7SXW6 = NUIvmoc.zzi(AfGFIA.eszJ2B0a, AfGFIA.aXYSYCVY);
    public static final Parcelable.Creator<PublicKeyCredentialDescriptor> CREATOR = new Lx1jI();

    public PublicKeyCredentialDescriptor(String str, byte[] bArr, List list) {
        VVpVRy.uTIfLNK0(str);
        try {
            this.njNibPNp = PublicKeyCredentialType.fromString(str);
            this.vo5p9AUA = (byte[]) VVpVRy.uTIfLNK0(bArr);
            this.gmzPK = list;
        } catch (PublicKeyCredentialType.MY3jR e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public boolean equals(Object obj) {
        List list;
        if (!(obj instanceof PublicKeyCredentialDescriptor)) {
            return false;
        }
        PublicKeyCredentialDescriptor publicKeyCredentialDescriptor = (PublicKeyCredentialDescriptor) obj;
        if (!this.njNibPNp.equals(publicKeyCredentialDescriptor.njNibPNp) || !Arrays.equals(this.vo5p9AUA, publicKeyCredentialDescriptor.vo5p9AUA)) {
            return false;
        }
        List list2 = this.gmzPK;
        if (list2 == null && publicKeyCredentialDescriptor.gmzPK == null) {
            return true;
        }
        return list2 != null && (list = publicKeyCredentialDescriptor.gmzPK) != null && list2.containsAll(list) && publicKeyCredentialDescriptor.gmzPK.containsAll(this.gmzPK);
    }

    public int hashCode() {
        return f5zilcb.Lx1jI.aXYSYCVY(this.njNibPNp, Integer.valueOf(Arrays.hashCode(this.vo5p9AUA)), this.gmzPK);
    }

    public List q1ORKN() {
        return this.gmzPK;
    }

    public byte[] qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 2, yxejkub(), false);
        yp21t1.AAnYcst.dUI84(parcel, 3, qLLw0g(), false);
        yp21t1.AAnYcst.jdF33N(parcel, 4, q1ORKN(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.njNibPNp.toString();
    }
}
