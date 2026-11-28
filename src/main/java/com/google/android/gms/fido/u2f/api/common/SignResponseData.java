package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.AliKj1I;
import com.google.android.gms.internal.fido.GU39Hcg;
import com.google.android.gms.internal.fido.W7Cnq5;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import h7yw4.JQAVH;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class SignResponseData extends ResponseData {
    public static final Parcelable.Creator<SignResponseData> CREATOR = new JQAVH();
    public final byte[] gmzPK;
    public final byte[] njNibPNp;
    public final String vo5p9AUA;
    public final byte[] zYD7SXW6;

    public SignResponseData(byte[] bArr, String str, byte[] bArr2, byte[] bArr3) {
        this.njNibPNp = (byte[]) VVpVRy.uTIfLNK0(bArr);
        this.vo5p9AUA = (String) VVpVRy.uTIfLNK0(str);
        this.gmzPK = (byte[]) VVpVRy.uTIfLNK0(bArr2);
        this.zYD7SXW6 = (byte[]) VVpVRy.uTIfLNK0(bArr3);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignResponseData)) {
            return false;
        }
        SignResponseData signResponseData = (SignResponseData) obj;
        return Arrays.equals(this.njNibPNp, signResponseData.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, signResponseData.vo5p9AUA) && Arrays.equals(this.gmzPK, signResponseData.gmzPK) && Arrays.equals(this.zYD7SXW6, signResponseData.zYD7SXW6);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(Arrays.hashCode(this.njNibPNp)), this.vo5p9AUA, Integer.valueOf(Arrays.hashCode(this.gmzPK)), Integer.valueOf(Arrays.hashCode(this.zYD7SXW6)));
    }

    public byte[] q1ORKN() {
        return this.njNibPNp;
    }

    public String qLLw0g() {
        return this.vo5p9AUA;
    }

    public String toString() {
        W7Cnq5 w7Cnq5EszJ2B0a = GU39Hcg.eszJ2B0a(this);
        AliKj1I aliKj1IELbhX59K = AliKj1I.eLbhX59K();
        byte[] bArr = this.njNibPNp;
        w7Cnq5EszJ2B0a.aXYSYCVY("keyHandle", aliKj1IELbhX59K.zDWsfFRp(bArr, 0, bArr.length));
        w7Cnq5EszJ2B0a.aXYSYCVY("clientDataString", this.vo5p9AUA);
        AliKj1I aliKj1IELbhX59K2 = AliKj1I.eLbhX59K();
        byte[] bArr2 = this.gmzPK;
        w7Cnq5EszJ2B0a.aXYSYCVY("signatureData", aliKj1IELbhX59K2.zDWsfFRp(bArr2, 0, bArr2.length));
        AliKj1I aliKj1IELbhX59K3 = AliKj1I.eLbhX59K();
        byte[] bArr3 = this.zYD7SXW6;
        w7Cnq5EszJ2B0a.aXYSYCVY("application", aliKj1IELbhX59K3.zDWsfFRp(bArr3, 0, bArr3.length));
        return w7Cnq5EszJ2B0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.dUI84(parcel, 2, q1ORKN(), false);
        yp21t1.AAnYcst.mK94T(parcel, 3, qLLw0g(), false);
        yp21t1.AAnYcst.dUI84(parcel, 4, yxejkub(), false);
        yp21t1.AAnYcst.dUI84(parcel, 5, this.zYD7SXW6, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public byte[] yxejkub() {
        return this.gmzPK;
    }
}
