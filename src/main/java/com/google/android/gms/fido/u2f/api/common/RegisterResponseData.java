package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.AliKj1I;
import com.google.android.gms.internal.fido.GU39Hcg;
import f5zilcb.Lx1jI;
import h7yw4.W7Cnq5;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class RegisterResponseData extends ResponseData {
    public static final Parcelable.Creator<RegisterResponseData> CREATOR = new W7Cnq5();
    public final String gmzPK;
    public final byte[] njNibPNp;
    public final ProtocolVersion vo5p9AUA;

    public RegisterResponseData(byte[] bArr, String str, String str2) {
        this.njNibPNp = bArr;
        try {
            this.vo5p9AUA = ProtocolVersion.fromString(str);
            this.gmzPK = str2;
        } catch (ProtocolVersion.MY3jR e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RegisterResponseData)) {
            return false;
        }
        RegisterResponseData registerResponseData = (RegisterResponseData) obj;
        return Lx1jI.eszJ2B0a(this.vo5p9AUA, registerResponseData.vo5p9AUA) && Arrays.equals(this.njNibPNp, registerResponseData.njNibPNp) && Lx1jI.eszJ2B0a(this.gmzPK, registerResponseData.gmzPK);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.vo5p9AUA, Integer.valueOf(Arrays.hashCode(this.njNibPNp)), this.gmzPK);
    }

    public byte[] q1ORKN() {
        return this.njNibPNp;
    }

    public String qLLw0g() {
        return this.gmzPK;
    }

    public String toString() {
        com.google.android.gms.internal.fido.W7Cnq5 w7Cnq5EszJ2B0a = GU39Hcg.eszJ2B0a(this);
        w7Cnq5EszJ2B0a.aXYSYCVY("protocolVersion", this.vo5p9AUA);
        AliKj1I aliKj1IELbhX59K = AliKj1I.eLbhX59K();
        byte[] bArr = this.njNibPNp;
        w7Cnq5EszJ2B0a.aXYSYCVY("registerData", aliKj1IELbhX59K.zDWsfFRp(bArr, 0, bArr.length));
        String str = this.gmzPK;
        if (str != null) {
            w7Cnq5EszJ2B0a.aXYSYCVY("clientDataString", str);
        }
        return w7Cnq5EszJ2B0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.dUI84(parcel, 2, q1ORKN(), false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.vo5p9AUA.toString(), false);
        yp21t1.AAnYcst.mK94T(parcel, 4, qLLw0g(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
