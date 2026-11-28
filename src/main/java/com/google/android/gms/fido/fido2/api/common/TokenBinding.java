package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.fido.HicDZW;
import f5zilcb.VVpVRy;
import java.util.Arrays;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import yyn8q.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class TokenBinding extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TokenBinding> CREATOR = new VI3TfJlk();
    public static final TokenBinding gmzPK = new TokenBinding(TokenBindingStatus.SUPPORTED.toString(), null);
    public static final TokenBinding zYD7SXW6 = new TokenBinding(TokenBindingStatus.NOT_SUPPORTED.toString(), null);
    public final TokenBindingStatus njNibPNp;
    public final String vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends Exception {
        public MY3jR(String str) {
            super(String.format("TokenBindingStatus %s not supported", str));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum TokenBindingStatus implements Parcelable {
        PRESENT("present"),
        SUPPORTED(SDKConstants.KEY_SUPPORTED),
        NOT_SUPPORTED("not-supported");

        public static final Parcelable.Creator<TokenBindingStatus> CREATOR = new N1vNRFSd();
        private final String zzb;

        TokenBindingStatus(String str) {
            this.zzb = str;
        }

        public static TokenBindingStatus fromString(String str) throws MY3jR {
            for (TokenBindingStatus tokenBindingStatus : values()) {
                if (str.equals(tokenBindingStatus.zzb)) {
                    return tokenBindingStatus;
                }
            }
            throw new MY3jR(str);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.zzb;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.zzb);
        }
    }

    public TokenBinding(String str, String str2) {
        VVpVRy.uTIfLNK0(str);
        try {
            this.njNibPNp = TokenBindingStatus.fromString(str);
            this.vo5p9AUA = str2;
        } catch (MY3jR e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TokenBinding)) {
            return false;
        }
        TokenBinding tokenBinding = (TokenBinding) obj;
        return HicDZW.eszJ2B0a(this.njNibPNp, tokenBinding.njNibPNp) && HicDZW.eszJ2B0a(this.vo5p9AUA, tokenBinding.vo5p9AUA);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.njNibPNp, this.vo5p9AUA});
    }

    public String q1ORKN() {
        return this.njNibPNp.toString();
    }

    public String qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 2, q1ORKN(), false);
        yp21t1.AAnYcst.mK94T(parcel, 3, qLLw0g(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
