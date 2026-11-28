package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NrKtFct {
    public Object aXYSYCVY;
    public PBNetworkCustomError eLbhX59K;
    public int eszJ2B0a;

    public NrKtFct(int i10, Object obj, PBNetworkCustomError networkCustomError) {
        Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = obj;
        this.eLbhX59K = networkCustomError;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NrKtFct)) {
            return false;
        }
        NrKtFct nrKtFct = (NrKtFct) obj;
        return this.eszJ2B0a == nrKtFct.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, nrKtFct.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, nrKtFct.eLbhX59K);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
        Object obj = this.aXYSYCVY;
        return ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "Error(statusCode=" + this.eszJ2B0a + ", ijrPaytmDataModel=" + this.aXYSYCVY + ", networkCustomError=" + this.eLbhX59K + ")";
    }
}
