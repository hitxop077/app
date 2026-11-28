package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h7yw4.N1vNRFSd;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class RegisterRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RegisterRequest> CREATOR = new N1vNRFSd();
    public final byte[] gmzPK;
    public final int njNibPNp;
    public final ProtocolVersion vo5p9AUA;
    public final String zYD7SXW6;

    public RegisterRequest(int i10, String str, byte[] bArr, String str2) {
        this.njNibPNp = i10;
        try {
            this.vo5p9AUA = ProtocolVersion.fromString(str);
            this.gmzPK = bArr;
            this.zYD7SXW6 = str2;
        } catch (ProtocolVersion.MY3jR e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterRequest)) {
            return false;
        }
        RegisterRequest registerRequest = (RegisterRequest) obj;
        if (!Arrays.equals(this.gmzPK, registerRequest.gmzPK) || this.vo5p9AUA != registerRequest.vo5p9AUA) {
            return false;
        }
        String str = this.zYD7SXW6;
        if (str == null) {
            if (registerRequest.zYD7SXW6 != null) {
                return false;
            }
        } else if (!str.equals(registerRequest.zYD7SXW6)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = ((Arrays.hashCode(this.gmzPK) + 31) * 31) + this.vo5p9AUA.hashCode();
        String str = this.zYD7SXW6;
        return (iHashCode * 31) + (str == null ? 0 : str.hashCode());
    }

    public byte[] q1ORKN() {
        return this.gmzPK;
    }

    public String qLLw0g() {
        return this.zYD7SXW6;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, yxejkub());
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA.toString(), false);
        yp21t1.AAnYcst.dUI84(parcel, 3, q1ORKN(), false);
        yp21t1.AAnYcst.mK94T(parcel, 4, qLLw0g(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.njNibPNp;
    }
}
